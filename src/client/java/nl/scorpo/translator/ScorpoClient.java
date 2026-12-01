package nl.scorpo.translator;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.Screens;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.HoverEvent;
import net.minecraft.network.chat.MutableComponent;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class ScorpoClient implements ClientModInitializer {
    /** Hoeveel van de laatste runenberichten er bij een klik op de chatknop vertaald worden. */
    private static final int AANTAL_BERICHTEN = 3;

    private static final Deque<String> BERICHTEN = new ArrayDeque<>();

    @Override
    public void onInitializeClient() {
        // Berichten van de server met runen krijgen een [Vertaal]-knop met hover-vertaling.
        ClientReceiveMessageEvents.MODIFY_GAME.register((message, overlay) -> {
            if (overlay) return message;
            String tekst = message.getString();
            if (!RuneTranslator.containsRunes(tekst)) return message;
            opslaan(tekst);
            return metKnop(message, tekst);
        });

        // Gewone spelerchat kunnen we niet aanpassen, maar we onthouden hem wel voor de knop onderaan.
        ClientReceiveMessageEvents.CHAT.register((message, signed, sender, params, timestamp) -> {
            String tekst = message.getString();
            if (RuneTranslator.containsRunes(tekst)) opslaan(tekst);
        });

        ScreenEvents.AFTER_INIT.register((client, screen, breedte, hoogte) -> {
            if (screen instanceof ChatScreen) {
                Button knop = Button.builder(Component.literal("Vertaal"), b -> vertaalLaatste())
                        .bounds(breedte - 62, hoogte - 36, 58, 16)
                        .build();
                Screens.getWidgets(screen).add(knop);
            }
        });
    }

    /** Vertaalt alleen het stuk vanaf de eerste rune, zonder naam of prefix ervoor. */
    private static String vertaalRunen(String tekst) {
        int start = -1;
        for (int i = 0; i < tekst.length(); i++) {
            if (RuneTranslator.isRune(tekst.charAt(i))) {
                start = i;
                break;
            }
        }
        if (start < 0) return "";
        return RuneTranslator.translate(tekst.substring(start));
    }

    private static Component metKnop(Component origineel, String tekst) {
        String vertaling = vertaalRunen(tekst);

        MutableComponent tooltip = Component.empty();
        tooltip.append(Component.literal(vertaling).withStyle(ChatFormatting.AQUA));
        tooltip.append(Component.literal("\n\nKlik om te kopiëren").withStyle(ChatFormatting.WHITE));

        MutableComponent knop = Component.literal(" [Vertaal]")
                .withStyle(stijl -> stijl
                        .withColor(ChatFormatting.AQUA)
                        .withHoverEvent(new HoverEvent.ShowText(tooltip))
                        .withClickEvent(new ClickEvent.CopyToClipboard(vertaling)));

        MutableComponent geheel = Component.empty();
        geheel.append(origineel);
        geheel.append(knop);
        return geheel;
    }

    private static void opslaan(String tekst) {
        synchronized (BERICHTEN) {
            BERICHTEN.addLast(tekst);
            while (BERICHTEN.size() > 100) BERICHTEN.removeFirst();
        }
    }

    private static void vertaalLaatste() {
        List<String> laatste = new ArrayList<>();
        synchronized (BERICHTEN) {
            List<String> alle = new ArrayList<>(BERICHTEN);
            int van = Math.max(0, alle.size() - AANTAL_BERICHTEN);
            laatste.addAll(alle.subList(van, alle.size()));
        }
        var speler = Minecraft.getInstance().player;
        if (speler == null) return;
        if (laatste.isEmpty()) {
            speler.sendSystemMessage(
                    Component.literal("Geen runenbericht gevonden.").withStyle(ChatFormatting.GRAY));
            return;
        }
        for (String bericht : laatste) {
            speler.sendSystemMessage(
                    Component.literal(vertaalRunen(bericht)).withStyle(ChatFormatting.AQUA));
        }
    }
}

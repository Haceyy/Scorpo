package nl.scorpo.translator;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.Screens;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.network.chat.Component;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class ScorpoClient implements ClientModInitializer {
    /** Hoeveel van de laatste Scorpo-berichten er bij een klik vertaald worden. */
    private static final int AANTAL_BERICHTEN = 3;
    private static final String NAAM = "Scorpo";

    private static final Deque<String> BERICHTEN = new ArrayDeque<>();

    @Override
    public void onInitializeClient() {
        // Servers sturen chat soms als "game message" en soms als echte chat; we luisteren naar beide.
        ClientReceiveMessageEvents.GAME.register((message, overlay) -> {
            if (!overlay) opslaan(message.getString());
        });
        ClientReceiveMessageEvents.CHAT.register((message, signed, sender, params, timestamp) ->
                opslaan(message.getString()));

        ScreenEvents.AFTER_INIT.register((client, screen, breedte, hoogte) -> {
            if (screen instanceof ChatScreen) {
                Button knop = Button.builder(Component.literal("Vertaal"), b -> vertaal())
                        .bounds(breedte - 62, hoogte - 36, 58, 16)
                        .build();
                Screens.getWidgets(screen).add(knop);
            }
        });
    }

    private static void opslaan(String tekst) {
        if (!tekst.contains(NAAM) || !RuneTranslator.containsRunes(tekst)) return;
        synchronized (BERICHTEN) {
            BERICHTEN.addLast(tekst);
            while (BERICHTEN.size() > 100) BERICHTEN.removeFirst();
        }
    }

    private static void vertaal() {
        List<String> laatste = new ArrayList<>();
        synchronized (BERICHTEN) {
            List<String> alle = new ArrayList<>(BERICHTEN);
            int van = Math.max(0, alle.size() - AANTAL_BERICHTEN);
            laatste.addAll(alle.subList(van, alle.size()));
        }
        var speler = Minecraft.getInstance().player;
        if (speler == null) return;
        if (laatste.isEmpty()) {
            speler.displayClientMessage(
                    Component.literal("Geen runenbericht van Scorpo gevonden.").withStyle(ChatFormatting.GRAY), false);
            return;
        }
        for (String bericht : laatste) {
            int i = bericht.indexOf(NAAM + ":");
            String runen = i >= 0 ? bericht.substring(i + NAAM.length() + 1) : bericht;
            String vertaling = RuneTranslator.translate(runen);
            speler.displayClientMessage(
                    Component.literal(NAAM + ": " + vertaling).withStyle(ChatFormatting.GOLD), false);
        }
    }
}

package nl.scorpo.translator;

import java.util.HashMap;
import java.util.Map;

public final class RuneTranslator {
    private static final Map<Character, String> RUNES = new HashMap<>();
    private static final Map<String, String> WORDS = new HashMap<>();

    static {
        // Runen -> letters (gebaseerd op de voorbeeldberichten)
        put('ᚪ', "a"); put('ᛒ', "b"); put('ᚳ', "k"); put('ᛞ', "d"); put('ᛖ', "e");
        put('ᚠ', "f"); put('ᚷ', "g"); put('ᚻ', "h"); put('ᛁ', "i"); put('ᛄ', "j");
        put('ᛃ', "j"); put('ᛚ', "l"); put('ᛗ', "m"); put('ᚾ', "n"); put('ᚩ', "o");
        put('ᛈ', "p"); put('ᚱ', "r"); put('ᛋ', "s"); put('ᛏ', "t"); put('ᚢ', "u");
        put('ᚹ', "w"); put('ᛉ', "z"); put('ᚣ', "y"); put('ᚦ', "th"); put('ᛝ', "ng");
        put('ᛜ', "ng"); put('ᚲ', "k"); put('ᚴ', "k"); put('ᚨ', "a"); put('ᚭ', "o");
        put('ᛇ', "ei"); put('ᛟ', "o"); put('ᛘ', "m"); put('ᛥ', "st");
        put('᛫', " "); put('᛬', " "); put('᛭', " ");

        // Woordenlijst: fonetische spelling van Scorpo -> correct Nederlands.
        // Voeg hier zelf woorden aan toe.
        WORDS.put("sie", "zie");
        WORDS.put("foor", "voor");
        WORDS.put("alfast", "alvast");
        WORDS.put("fanafond", "vanavond");
        WORDS.put("soek", "zoek");
        WORDS.put("sukkes", "succes");
        WORDS.put("fan", "van");
        WORDS.put("fer", "ver");
    }

    private static void put(char c, String s) { RUNES.put(c, s); }

    public static boolean isRune(char c) { return c >= 0x16A0 && c <= 0x16FF; }

    public static boolean containsRunes(String s) {
        for (int i = 0; i < s.length(); i++) if (isRune(s.charAt(i))) return true;
        return false;
    }

    public static String translate(String text) {
        StringBuilder sb = new StringBuilder();
        for (char c : text.toCharArray()) {
            if (isRune(c)) sb.append(RUNES.getOrDefault(c, "?"));
            else sb.append(c);
        }
        String[] words = sb.toString().trim().split("\\s+");
        StringBuilder out = new StringBuilder();
        for (String w : words) {
            if (out.length() > 0) out.append(' ');
            out.append(WORDS.getOrDefault(w, w));
        }
        String r = out.toString();
        return r.isEmpty() ? r : Character.toUpperCase(r.charAt(0)) + r.substring(1);
    }
}

import java.util.HashMap;

public class OOPSBannerApp {

    public static HashMap<Character, String[]> createCharacterMap() {
        HashMap<Character, String[]> charMap = new HashMap<>();

        // 1. Use HashMap to store ASCII art patterns [cite: 13, 73]
        charMap.put('O', new String[]{
            "  ***  ",
            " *   * ",
            "*     *",
            "*     *",
            "*     *",
            " *    * ",
            "  *** "
        });

        charMap.put('P', new String[]{
            "***** ",
            "*   * ",
            "*   * ",
            "***** ",
            "* ",
            "* ",
            "* "
        });

        charMap.put('S', new String[]{
            " **** ",
            "*     ",
            " *    ",
            "   *",
            "     *",
            "      *",
            " **** "
        });

        return charMap;
    }

    public static void displayBanner(String message, HashMap<Character, String[]> charMap) {
        int patternHeight = 7; // [cite: 105]

        // Outer loop for each line (row) of the banner [cite: 21, 46]
        for (int line = 0; line < patternHeight; line++) {
            StringBuilder sb = new StringBuilder(); // [cite: 16, 47]
            
            // Inner loop for each character in "OOPS" [cite: 21, 48]
            for (char ch : message.toCharArray()) {
                String[] pattern = charMap.get(Character.toUpperCase(ch)); // [cite: 51]
                if (pattern != null) {
                    sb.append(pattern[line]).append("  "); // [cite: 52]
                }
            }
            System.out.println(sb.toString()); // [cite: 53]
        }
    }

    public static void main(String[] args) {
        HashMap<Character, String[]> charMap = createCharacterMap(); // [cite: 138]
        String message = "OOPS"; // [cite: 136]
        displayBanner(message, charMap); // [cite: 137]
    }
}

import java.util.HashMap;

public class OOPS_APP {

    public static void main(String[] args) {

        // Step 1: Create HashMap to store patterns
        HashMap<Character, String[]> patternMap = new HashMap<>();

        // Step 2: Add patterns
        patternMap.put('O', new String[]{
                "  ****  ",
                " **  ** ",
                "**    **",
                "**    **",
                "**    **",
                " **  ** ",
                "  ****  "
        });

        patternMap.put('P', new String[]{
                "****** ",
                "**   **",
                "****** ",
                "**     ",
                "**     ",
                "**     ",
                "**     "
        });

        patternMap.put('S', new String[]{
                " ******",
                "**     ",
                "**     ",
                " ***** ",
                "     **",
                "     **",
                "****** "
        });

        // Step 3: Word to print
        String word = "OOPS";

        // Step 4: Loop row-wise
        for (int i = 0; i < 7; i++) {

            StringBuilder line = new StringBuilder();

            // Step 5: Loop character-wise
            for (char ch : word.toCharArray()) {
                String[] pattern = patternMap.get(ch);

                if (pattern != null) {
                    line.append(pattern[i]).append(" ");
                } else {
                    line.append("??????? "); // fallback
                }
            }

            System.out.println(line);
        }
    }
}
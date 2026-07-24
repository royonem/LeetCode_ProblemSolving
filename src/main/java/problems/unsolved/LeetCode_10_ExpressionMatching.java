package problems.unsolved;

// On hold, unsolved
public class LeetCode_10_ExpressionMatching {
    public static boolean isMatch(String s, String p) {
        int j = 0;
        String pChar = "";
        String sChar = "";
        boolean isNormal = false;
        boolean isAny = false;
        boolean preceder = false;
        boolean anyPreceder = false; // .*
        boolean normalPreceder = false; // a*
        boolean normalSingle = false; // a
        boolean anySingle = false; // .
        System.out.println("s length = " + s.length());
        System.out.println("p length = " + p.length());

        for (int i = 0; i < s.length() + p.length(); i++) {
            System.out.println("");
            System.out.println("New For Loop running at index i = " + (i));
            System.out.println("j = " + j);
            System.out.println("preceder " + preceder);
            System.out.println("");

            // Check if both have exceeded string length while passing all former checks
            if (i == s.length() && j == p.length()) {
                return true;
            }
            // check if s character can be found
            if (i < s.length()) {
                sChar = charFromS(s, i);
            } else if (preceder){ // if not just move the j counter
                j++;
                continue;
            }

            // Reset all tags
            isNormal = false;
            isAny = false;
            preceder = false;
            anyPreceder = false; // .*
            normalPreceder = false; // a*
            normalSingle = false; // a
            anySingle = false; // .

            // Check if p character can be found
            if (j < p.length()) {
                // Check if preceder and move up j tracker by 2
                if (j < p.length() - 1 && p.substring(j, j + 2).endsWith("*")) {
                    preceder = true;
                    pChar = p.substring(j, j + 1);
                    j += 2;
                } else {
                    // If not preceder, move up j tracker by 1
                    pChar = String.valueOf(p.charAt(j));
                    j++;
                }
            } else {
                // if next P character can't be found...????
                pChar = "null";
            }

            // check for the 'any' symbol
            if (pChar.startsWith(".")) {
                isAny = true;
            } else {
                isNormal = true;
            }

            // assign final tags
            if (isAny && preceder) {
                anyPreceder = true;
                System.out.println("any preceder given");
            }
            if (isNormal && preceder) {
                normalPreceder = true;
                System.out.println("normal preceder given");
            }
            if (isNormal && !preceder) {
                normalSingle = true;
                System.out.println("normal single given");
            }
            if (isAny && !preceder) {
                anySingle = true;
                System.out.println("any single given");

            }

            System.out.println("sChar = " + sChar);
            System.out.println("pChar = " + pChar);

            // Final Logic Check
            if (normalSingle) {
                if (!sChar.equals(pChar)) {
                    return false;
                }
            }

            if (normalPreceder) {
                System.out.println("normal preceder");
                if (!sChar.equals(pChar)) {
                    System.out.println("non match");
                }
                System.out.println("i = " + i);

                int counter = 0;

                while (sChar.equals(pChar) && i + counter < s.length()) {
                    sChar = charFromS(s, i + counter);
                    counter++;
                    System.out.println("counter check = " + counter);
                    System.out.println("sChar = " + sChar);
                    System.out.println("pChar = " + pChar);
                    if (!sChar.equals(pChar)) {
                        counter--;
                    }
                }
                i += counter - 1;
            }

            if (anySingle) {
                System.out.println("any single");
                continue;
            }

            if (anyPreceder) {
                System.out.println("any preceder");
                int counter = 0;
                String nextLetter = charFromS(s, i + counter);
                while (sChar.equals(nextLetter) && counter < s.length()) {
                    nextLetter = charFromS(s, i + counter);
                    counter++;
                    System.out.println("counter" + counter);
                    if (!sChar.equals(nextLetter)) {
                        counter--;
                    }
                }
                i += counter - 1;
            }
        }
        return true;
    }

    static String charFromS(String s, int i) {
        return String.valueOf(s.charAt(i));
    }
}

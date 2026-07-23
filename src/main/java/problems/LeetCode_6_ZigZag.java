package problems;

import java.util.ArrayList;
import java.util.List;

public class LeetCode_6_ZigZag {

    public static String firstAttempt(String s, int numRows) {
        int length = s.length();
        if (numRows >= length || numRows == 1 || length <= 2) {
            return s;
        }
        List<StringBuilder> rows = new ArrayList<>();
        for (int j = 0; j < numRows; j++) {
            rows.add(new StringBuilder());
        }

        int currentRow = 0;
        boolean goingDown = true;

        for (char c : s.toCharArray()) {
            rows.get(currentRow).append(c);
            if (currentRow == numRows - 1) {
                goingDown = false;
            }
            if (currentRow == 0) {
                goingDown = true;
            }
            if (!goingDown) {
                currentRow--;
            }
            if (goingDown) {
                currentRow++;
            }
        }
        StringBuilder finalBuilder = new StringBuilder();

        for (StringBuilder row : rows) {
            finalBuilder.append(row);
        }
        return finalBuilder.toString();
    }
}

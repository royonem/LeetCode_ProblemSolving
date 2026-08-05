
import static problems.math.X_LeetCode_1071_GreatestCommonDivisorString.gcdOfStrings;

class Solution {
    public static void main(String[] args) {
        int[] input = {7, 9, 2, 3, 1, 1};
        String first = "aba";
        String second = "abaaba";

        String result = gcdOfStrings(first, second);
        System.out.println("result = " + result);
    }
}

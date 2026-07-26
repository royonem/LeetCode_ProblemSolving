
import java.util.Arrays;
import static problems.LeetCode_268_MissingNumber.missingNumber;

class Solution {
    public static void main(String[] args) {
        int[] input = {7, 4, 0, 1, 3, 6, 5};
        System.out.println("input = " + Arrays.toString(input));

        int result = missingNumber(input);
        System.out.println("result = " + result);
    }
}

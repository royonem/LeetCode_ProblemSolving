package problems;

/*
Given an array nums containing n distinct numbers in the range [0, n],
return the only number in the range that is missing from the array.
 */

import java.util.Arrays;

/*
Thought Process: Find the max first to find the range since it starts at 0
Looping through all of them trying to find a max sounds inefficient
and I don't think there's a built-in method for finding a max int in an array
Next train of thought leads me to just cycling through all of them and figuring out the max along the way.
Sounds efficient but how? Maybe I do need to find the minimum?
New train of thought. What if just track 2 numbers? And if they're not back to back then I find the missing.
Just re-read the problem and there is a max. It's the array size.
Should take time to read problems more carefully. Does the max help if it's given? I wonder.
Finished first solution but it's not as efficient compared to my peers.
Thinking about trying one without sorting arrays and retrying min and max.
 */
// 4 7 0 1 3 6 5 max = 7 answer = 2
// sum = 26 max Sum = (7 x 8) / 2 = 28
// 3 0 7 6 4 1 2
// 26 / 7 = 3 with 5 left over
// 26 / 8 = 3 with 2 left over

// 0 1 3
// sum = 4 max sum = 6
// 7 / 3 = 2 with 1 left over
// 4 / 4 = 1 with 0 left over

// 0 1 3 4 5
// 13 / 5 = 2 with 3 left over

// 1 2 3 4 5 = answer = 0
// 15 / 5 = 3 with 0 left over

// 0 1 = 2 answer
// 1 / 2 = 0 with 1 left over

// 1 2 = 0 answer
// 3 / 2 = 1 with 1 left over
public class LeetCode_268_MissingNumber {
    // Using sort arrays
    public static int missingNumberSort(int[] nums) {
        Arrays.sort(nums);
        int max = nums.length;

        if (max == 2 && nums[0] == 0 && nums[1] == 1) {
            return 2;
        }

        for (int i = 0; i < max - 1; i++) {
            if (nums[i+1] - nums[i] != 1) {
                return ++nums[i];
            }
            if (i == max - 2  && nums[i+1] == max - 1) {
                System.out.println(max - 1);
                System.out.println(nums[i+1]);
                return max;
            }
        }
        return nums[0] == 1 ? 0 : 1;
    }

    public static int missingNumber(int[] nums) {
        int max = nums.length;
        int maxSum = (max * (max + 1)) / 2;
        int sum = 0;
        for (int i = 0; i < max; i++) {
            sum += nums[i];
        }
        return maxSum - sum;
    }
}

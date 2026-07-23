package problems;

import java.util.Arrays;

public class LeetCode_16_ThreeSumClosest {
    public static int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums);
        int closestSum = Integer.MAX_VALUE;
        int closestDifference = Math.abs(closestSum - target);
        if (nums.length == 3) {
            return nums[0] + nums[1] + nums[2];
        }

        for (int i = 0; i < nums.length - 2; i++) {
            int right = nums.length - 1;
            int left = 1 + i;

            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];
                int difference = Math.abs(sum - target);
                if (difference == 0) {
                    return sum;
                }
                if (difference < closestDifference) {
                    closestDifference = difference;
                    closestSum = sum;
                }
                if (sum > target) {
                    right++;
                } else {
                    left++;
                }
            }
        }
        return closestSum;
    }
}


package problems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class LeetCode_15_ThreeSum {

    // Sort version
    public static List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums);

        for (int i = 0; i < nums.length - 2; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }
            int right = nums.length - 1;
            int left = 1 + i;

            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];
                if (sum == 0) {
                    result.add(Arrays.asList(nums[i], nums[left], nums[right]));

                    while (left < right && nums[left] == nums[left + 1]) {
                        left++;
                    }
                    while (left < right && nums[right] == nums[right - 1]) {
                        right--;
                    }
                }
                if (sum < 0) {
                    left++;
                } else {
                    right--;
                }
            }
        }
        return result;
    }

    /*
    public static List<List<Integer>> threeSumOG(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();

        for (int i = 0; i < nums.length; i++) {
            int right = nums.length - 1;
            int middle = 1;
            int counter = 0;
            System.out.println("right = " + right);
            System.out.println("middle = " + middle);
            System.out.println("i = " + i);
            while (middle < right) {
                if (nums[i] + nums[middle] + nums[right] == 0) {
                    List<Integer> group = new ArrayList<>();
                    group.add(nums[i]);
                    group.add(nums[middle]);
                    group.add(nums[right]);
                    result.add(group);
                    System.out.println(group);
                }
                if (counter % 2 == 0) {
                    counter++;
                    middle++;
                } else {
                    counter++;
                    right--;
                }
            }
        }
        return result;
    }
     */
}




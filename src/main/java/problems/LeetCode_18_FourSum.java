package problems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/*
Given an array nums of n integers, return an array of all the
unique quadruplets [nums[a], nums[b], nums[c], nums[d]] such that:
0 <= a, b, c, d < n
a, b, c, and d are distinct.
nums[a] + nums[b] + nums[c] + nums[d] == target
You may return the answer in any order.
 */
// 0 4 4 4 = 0-3 6-11
// 1 3 4 4 = 4, 5, 6-10 6-10
// 12
// 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13 14, 15
// 0, 0, 0, 0, 1, 3, 4, 4, 4, 4, 4,   4,  7,  8, 8,  8
public class LeetCode_18_FourSum {
    // Getting nowhere with this one
    /* public static List<List<Integer>> fourSum(int[] nums, int target) {
        List<List<Integer>> result = new ArrayList<>();
        int d = nums.length - 1;

        for (int a = 0; a < d - 2; a++) {
            int b = a + 1;
            int c = d - 1;
            int sum = nums[a] + nums[b] + nums[c] + nums[d];

            System.out.println("new for loop");
            System.out.println("index list = " + a + " " + b + " " + c + " " + d);
            System.out.println("a b c d = " + nums[a] + " " + nums[b] + " " + nums[c] + " " + nums[d]);

            if (a > 0 && nums[a] == nums[a - 1]) {
                System.out.println("duplicate a++");
                System.out.println("");
                continue;
            }
            if (d < nums.length - 1 && nums[d] == nums[d + 1]) {
                System.out.println("duplicate d--");
                System.out.println("");
                a--;
                d--;
                continue;
            }


            while (b < c) {
                sum = nums[a] + nums[b] + nums[c] + nums[d];
                System.out.println("");
                System.out.println("new while loop");
                System.out.println("sum = " + sum);
                System.out.println("index list = " + a + " " + b + " " + c + " " + d);
                System.out.println("a b c d = " + nums[a] + " " + nums[b] + " " + nums[c] + " " + nums[d]);

                if (sum == target) {
                    result.add(Arrays.asList(nums[a], nums[b], nums[c], nums[d]));
                    System.out.println("Combination added. a b c d = " + nums[a] + " " + nums[b] + " " + nums[c] + " " + nums[d]);
                    System.out.println("index list = " + a + " " + b + " " + c + " " + d);
                    b++;
                }
                if (sum < target) {
                    System.out.println("sum too small add b");
                    b++;
                }
                if (sum > target) {
                    System.out.println("sum too big minus c");
                    c--;
                }
            }
            if (sum >= target) {
                a--;
                d--;
            }
            System.out.println("");
        }
        return result;
    }
     */

    public static List<List<Integer>> fourSum(int[] nums, int target) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums);
        int a = 0;
        int d = nums.length - 1;

        for (; a < d - 2; a++) {
            if (a > 0 && nums[a] == nums[a - 1]) {
                continue;
            }
            for (; d > a + 2; d--) {
                if (d < nums.length - 1 && nums[d] == nums[d + 1]) {
                    continue;
                }
                int b = a + 1;
                int c = d - 1;
                while (b < c) {
                    long sum = (long) nums[a] + nums[b] + nums[c] + nums[d];
                    if (sum == target) {
                        result.add(Arrays.asList(nums[a], nums[b], nums[c], nums[d]));
                        while (nums[b + 1] == nums[b] && b < c) {
                            b++;
                        }
                        while (nums[c] == nums[c - 1] && b < c) {
                            c--;
                        }
                        b++;
                        c--;
                    }
                    if (sum < target) {
                        b++;
                    }
                    if (sum > target) {
                        c--;
                    }
                }
            }
            d = nums.length - 1;
        }
        return result;
    }
}

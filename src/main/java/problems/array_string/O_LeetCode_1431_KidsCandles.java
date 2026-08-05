package problems.array_string;

import java.util.ArrayList;
import java.util.List;
/*
There are n kids with candies. You are given an integer array candies,
where each candies[i] represents the number of candies the ith kid has, and an integer extraCandies,
denoting the number of extra candies that you have.
Return a boolean array result of length n, where result[i] is true if,
after giving the ith kid all the extraCandies, they will have the greatest number of candies
among all the kids, or false otherwise.
Note that multiple kids can have the greatest number of candies.
 */
/*
Solved in like 5 minutes with 90th percentile and above for both time and space. Truly Easy.
 */
public class O_LeetCode_1431_KidsCandles {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        int greatest = 0;
        for (int candy : candies) {
            if (candy > greatest) greatest = candy;
        }
        List<Boolean> greater = new ArrayList<>();
        for (int candy : candies) {
            if (candy + extraCandies >= greatest) {
                greater.add(true);
            } else {
                greater.add(false);
            }
        }
        return greater;
    }
}

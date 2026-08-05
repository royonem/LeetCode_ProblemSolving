package problems.array_string;

/*
You have a long flowerbed in which some of the plots are planted, and some are not.
However, flowers cannot be planted in adjacent plots.
Given an integer array flowerbed containing 0's and 1's, where 0 means empty and 1 means not empty,
and an integer n, return true if n new flowers can be planted in the flowerbed
without violating the no-adjacent-flowers rule and false otherwise.
 */
/*
This one feels easy at a glance but slightly tricky because it's new.
Find the max first then compare it to n? Or is that less efficient?
000 can technically fit 2 but not if there are 1's on either side
Oh man this feels easy but yeah like I said before, trickier than I thought.
DO i have to use a double for loop for this? Should I be using stack?
Maybe I should add a 2nd array.
 */
public class LeetCode_605_CanPlaceFlowers {
    // 1 hour. trying to check every 2nd. Self Solved.
    public boolean canPlaceFlowersOld(int[] flowerbed, int n) {
        int length = flowerbed.length;
        if (n == 0) return true;
        if (length == 1) {
            return flowerbed[0] == 0;
        }
        int counter = 0;
        for (int i = 0; i < length; i+=2) {
            if (i == 0) {
                if (flowerbed[i] == 0 && flowerbed[i + 1] == 0) counter++;
                continue;
            }
            if (i == length - 1) {
                if (flowerbed[i] == 0 && flowerbed[i - 1] == 0) counter++;
                continue;
            }
            if (i == length - 2) {
                if (flowerbed[i] == 0 && flowerbed[i - 1] == 0 && flowerbed[i + 1] == 0) {
                    counter++;
                } else {
                    i--;
                }
                continue;
            }
            if (flowerbed[i] == 0) {
                if (flowerbed[i + 1] == 0 && flowerbed[i - 1] == 0) {
                    counter++;
                } else {
                    i--;
                }
            }
        }
        return counter >= n;
    }

    // Cleaner Code. AI Help
    public boolean canPlaceFlowers(int[] flowerbed, int n) {
        int counter = 0;
        for (int i = 0; i < flowerbed.length && counter < n; i++) {
            boolean leftOk = false;
            boolean rightOk = false;
            if (i == 0 || flowerbed[i - 1] == 0)  leftOk = true;
            if (i == flowerbed.length - 1 || flowerbed[i + 1] == 0) rightOk = true;
            if (flowerbed[i] == 0 && leftOk && rightOk) {
                counter++;
                flowerbed[i] = 1;
            }
        }
        return counter >= n;
    }
}

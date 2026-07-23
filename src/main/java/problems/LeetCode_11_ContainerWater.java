package problems;

public class LeetCode_11_ContainerWater {

    // intuition version (failed, shouldn't be 2 tallest heights)
    public static int maxAreaFail(int[] height) {
        int edge1Height = 0;
        int edge1Spot = -1;
        int edge2Height = 0;
        int edge2Spot = -1;
        int[] secondArray = new int[height.length];

        for (int i = 0; i < height.length; i++) {
            if (height[i] > edge1Height) {
                edge1Height = height[i];
                edge1Spot = i;
            }
        }
        for (int i = 0; i < height.length; i++) {
            if (i == edge1Spot) {
                secondArray[i] = -1;
            } else {
                secondArray[i] = height[i];
            }
        }

        for (int j = 0; j < secondArray.length; j++) {
            if (secondArray[j] > edge2Height) {
                edge2Height = secondArray[j];
                edge2Spot = j;
            }
        }
        return Math.abs((edge1Spot - edge2Spot) * edge2Height);
    }

    // testing with a different equals case
    public static int maxAreaEqualsTest(int[] height) {
        int leftPoint = 0;
        int rightPoint = height.length - 1;
        int leftHeight = height[leftPoint];
        int rightHeight = height[rightPoint];
        int maxVolume = Math.min(leftHeight, rightHeight);

        while (height.length > 2 && leftPoint < rightPoint) {
            leftHeight = height[leftPoint];
            rightHeight = height[rightPoint];
            int theoryVolume = (rightPoint - leftPoint) * Math.min(leftHeight, rightHeight);
            if (theoryVolume > maxVolume) {
                maxVolume = theoryVolume;
            }
            if (leftHeight > rightHeight) {
                rightPoint--;
            }
            if (rightHeight > leftHeight) {
                leftPoint++;
            }
            if (leftHeight == rightHeight && (rightPoint - leftPoint > 1)) {
                if (height[leftPoint + 1] > height[rightPoint - 1]) {
                    rightPoint--;
                } else {
                    leftPoint++;
                }
            }
        }
        return maxVolume;
    }

    // final test
    public static int maxArea(int[] height) {
        int leftPoint = 0;
        int rightPoint = height.length - 1;
        int maxVolume = 0;

        while (leftPoint < rightPoint) {
            int leftHeight = height[leftPoint];
            int rightHeight = height[rightPoint];
            int theoryVolume = (rightPoint - leftPoint) * Math.min(leftHeight, rightHeight);
            if (theoryVolume > maxVolume) {
                maxVolume = theoryVolume;
            }
            if (leftHeight > rightHeight) {
                rightPoint--;
            } else {
                leftPoint++;
            }
        }
        return maxVolume;
    }
}

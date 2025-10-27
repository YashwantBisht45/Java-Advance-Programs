public class TrappingRainWater {

    public static void trap(int[] heights) {
        int n = heights.length;
        int[] leftMax = new int[n];
        int[] rightMax = new int[n];

        leftMax[0] = heights[0];
        rightMax[n - 1] = heights[n - 1];

        // Fill leftMax array
        for (int i = 1; i < n; i++) {
            leftMax[i] = Math.max(leftMax[i - 1], heights[i - 1]);
        }

        // Fill rightMax array
        for (int i = n - 2; i >= 0; i--) {
            rightMax[i] = Math.max(rightMax[i + 1], heights[i + 1]);
        }

        // Calculate total trapped water
        int waterTrapped = 0;
        for (int i = 0; i < n; i++) {
            int currWater = Math.min(leftMax[i], rightMax[i]) - heights[i];
            if (currWater > 0) {
                waterTrapped += currWater;
            }
        }

        System.out.println("Water Trapped = " + waterTrapped);
    }

    public static void main(String[] args) {
        int[] heights = {4, 2, 0, 6, 3, 2, 5};
        trap(heights);
    }
}

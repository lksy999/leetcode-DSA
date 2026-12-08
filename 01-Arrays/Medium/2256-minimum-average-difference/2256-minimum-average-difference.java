class Solution {
    public int minimumAverageDifference(int[] nums) {
        long totalSum = 0;

        for (int num : nums) {
            totalSum += num;
        }

        long leftSum = 0;
        long minDiff = Long.MAX_VALUE;
        int answer = 0;

        for (int i = 0; i < nums.length; i++) {
            leftSum += nums[i];

            long rightSum = totalSum - leftSum;

            long leftAvg = leftSum / (i + 1);

            long rightAvg = (i == nums.length - 1)
                    ? 0
                    : rightSum / (nums.length - i - 1);

            long diff = Math.abs(leftAvg - rightAvg);

            if (diff < minDiff) {
                minDiff = diff;
                answer = i;
            }
        }

        return answer;
    }
}
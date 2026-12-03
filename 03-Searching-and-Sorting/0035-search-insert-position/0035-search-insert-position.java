class Solution {

    public int searchInsert(int[] nums, int target) {

        int n = nums.length;

        for (int i = 0; i < n; i++) {
            if (nums[i] >= target) {
                return i;
            }
        }

        return n;
    }

    public static void main(String[] args) {

        int nums[] = {2, 3, 4, 5, 6};
        int search = 4;

        Solution obj = new Solution();

        int result = obj.searchInsert(nums, search);

        System.out.println("Insertion position: " + result);
    }
}
class Solution {
    public boolean isPalindrome(String s) {
        // Convert to lowercase
        s = s.toLowerCase();

        // Remove spaces and special characters
        s = s.replaceAll("[^a-z0-9]", "");

        // Initialize two pointers
        int left = 0;
        int right = s.length() - 1;

        // Compare characters
        while (left < right) {

            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }
}
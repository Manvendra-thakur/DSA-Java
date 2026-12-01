class Solution {
    public String longestPalindrome(String s) {
        if (s == null || s.length() < 1) {
            return "";
        }

        int start = 0;
        int maxLen = 1;

        for (int i = 0; i < s.length(); i++) {
            // Odd length palindrome (center at i)
            int len1 = expandAroundCenter(s, i, i);
            // Even length palindrome (center between i and i+1)
            int len2 = expandAroundCenter(s, i, i + 1);

            int currMax = Math.max(len1, len2);
            if (currMax > maxLen) {
                maxLen = currMax;
                start = i - (currMax - 1) / 2;
            }
        }

        return s.substring(start, start + maxLen);
    }

    private int expandAroundCenter(String s, int left, int right) {
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
        }
       
        return right - left - 1;
    }
}
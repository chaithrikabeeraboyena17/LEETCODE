class Solution {
    public String minWindow(String s, String t) {
        if (s.length() < t.length()) {
            return "";
        }

        // Frequency array for all 128 ASCII characters
        int[] targetCount = new int[128];
        for (char c : t.toCharArray()) {
            targetCount[c]++;
        }

        int left = 0;
        int right = 0;
        int required = t.length(); // Total characters needed to form a valid window
        int minLen = Integer.MAX_VALUE;
        int startIndex = 0;

        while (right < s.length()) {
            char rightChar = s.charAt(right);

            // If this character is needed, decrease the required count
            if (targetCount[rightChar] > 0) {
                required--;
            }
            // Decrement count in map (characters not in t will go negative)
            targetCount[rightChar]--;
            right++;

            // When all characters from t are inside the window, try to shrink from the left
            while (required == 0) {
                // Update minimum window if the current one is smaller
                if (right - left < minLen) {
                    minLen = right - left;
                    startIndex = left;
                }

                char leftChar = s.charAt(left);
                // Put the left character back into our needed counts
                targetCount[leftChar]++;

                // If its count goes above 0, we just lost a required character
                if (targetCount[leftChar] > 0) {
                    required++;
                }
                left++;
            }
        }

        return minLen == Integer.MAX_VALUE ? "" : s.substring(startIndex, startIndex + minLen);
    }
}

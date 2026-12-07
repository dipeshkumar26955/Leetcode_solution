class Solution {
    public int lengthOfLongestSubstring(String s) {
        // HashSet<Character> hs1 = new HashSet<>();
        // int n=s.length();
        // int count=0;
        // for(int i=0;i<n;i++){
        //     if(hs1.contains(s.charAt(i))){
        //         return count;
        //     }
        //     hs1.add(s.charAt(i));
        //     count++;
        // }
        // return count;
                   
        int n = s.length();
        int[] freq = new int[256];
        int maxLen = 0;
        int left = 0;
        for (int right = 0; right < n; right++) {
            while (freq[s.charAt(right)] > 0) {
                freq[s.charAt(left)]--;
                left++;
            }
            freq[s.charAt(right)]++;
            maxLen = Math.max(maxLen, right - left + 1);
        }
        return maxLen;
    }
}
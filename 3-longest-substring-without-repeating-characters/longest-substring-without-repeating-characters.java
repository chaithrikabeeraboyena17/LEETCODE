class Solution {
    public int lengthOfLongestSubstring(String s) {
        // HashSet<Character> seen=new HashSet<>();
        // int l=0;
        // int maxlen=0;
        // for(int r=0;r<s.length();r++){
        //     while(seen.contains(s.charAt(r))){
        //         seen.remove(s.charAt(l));
        //          l++;
        //     }
        //     seen.add(s.charAt(r));
        //     maxlen=Math.max(maxlen,r-l+1);
        // }

 return helper(s,0,0,new HashSet<>(),0);
    }
    public int helper(String s,int l,int r,HashSet<Character> seen,int maxLen){
        if(r==s.length()) return maxLen;
        while(seen.contains(s.charAt(r))){
            seen.remove(s.charAt(l));
            return helper(s,l+1,r,seen,maxLen);
        }
        seen.add(s.charAt(r));
        maxLen=Math.max(maxLen,r-l+1);
        return helper(s,l,r+1,seen,maxLen);
    }
}
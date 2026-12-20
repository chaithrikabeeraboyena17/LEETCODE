class Solution {
    public long subArrayRanges(int[] nums) {
        long total=0;
        for(int i=0;i<nums.length;i++){
            int minVal=nums[i];
            int maxVal=nums[i];
            for(int j=i;j<nums.length;j++){
            minVal=Math.min(nums[j],minVal);
            maxVal=Math.max(nums[j],maxVal);
            
            total+=(long)(maxVal-minVal);
            }
        }
        return total;
    }
}
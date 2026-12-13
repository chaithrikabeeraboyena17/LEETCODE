class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        // int cnt=0;
        // int maxi=0;
        // for(int num:nums){
        //     if(num==1){
        //         cnt++;
        //     maxi=Math.max(maxi,cnt);
        //     }
        //     else{
        //         cnt=0;
        //     }
        // }
        // return maxi;
        return helper(nums,0,0,0);
    }
    public int helper(int[] nums,int left,int cnt,int maxi){
          if(left>=nums.length) return maxi;
          if(nums[left]==1) {
            cnt++;
            maxi=Math.max(maxi,cnt);
            }
            else{
                cnt=0;
            }
            return helper(nums,left+1,cnt,maxi);
    }
}
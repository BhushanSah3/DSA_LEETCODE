class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int n= nums.length;
        int cursum=0;
        int left=0;
        int ans=Integer.MAX_VALUE;

        for(int right=0;right<n;right++){
            cursum+= nums[right];   

            while(cursum>=target){
                ans=Math.min(ans,right-left+1);
                cursum -=nums[left];
                left++;
            }
            
        }
        
        return ans==Integer.MAX_VALUE? 0:ans;
    }
}
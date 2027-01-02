class Solution {
    public int subarraySum(int[] nums, int k) {
        int presum=0;
        int count=0;
        HashMap<Integer, Integer> hm= new HashMap<>();
        hm.put(0,1);
        
        for(int i=0;i<nums.length;i++){
            presum+=nums[i];
            int remove =presum-k;
            count= count+ hm.getOrDefault(remove,0);
            hm.put(presum, hm.getOrDefault(presum,0)+1);

        }
        return count;
    }
}
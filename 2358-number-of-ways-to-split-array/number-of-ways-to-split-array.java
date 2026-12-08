class Solution {
    public int waysToSplitArray(int[] nums) {
        int n=nums.length;
        long tt=0;
        for(int i:nums)tt+=i;

      long l=0;
        
        int ans=0;
        for(int i=0;i<n-1;i++){

            l+=nums[i];

            long r=tt-l;

            if(l>=r){
                ans++;
            }

        }

        return ans;
    }
}
class Solution {
    public int maxOperations(int[] nums, int k) {
        Arrays.sort(nums);
        System.out.println(Arrays.toString(nums));
        int ans=0;

        int l=0,r=nums.length-1;

        while(l<r){
            int val=nums[l]+nums[r];
            System.out.println(val);
            if(val==k){
                ans++;
                r--;l++;
            
            }else if(val > k){
                r--;
            }else{
                l++;
            }
        }

        return ans;
    }
}
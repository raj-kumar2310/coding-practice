class Solution {
    public void moveZeroes(int[] nums) {
        int n=nums.length;
        int p=0;
        
        for(int i:nums){
            if(i!=0){
                nums[p]=i;
                p++;
            }
        }

        for(int i=p;i<n;i++){
            nums[i]=0;
        }

        
    }
}
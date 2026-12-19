class Solution {
    public void moveZeroes(int[] nums) {
        int n=nums.length;
        int s=0;
        
        for(int i=0;i<n;i++){
            if(nums[i]!=0){
               int t=nums[s];
               nums[s]=nums[i];
               nums[i]=t;
                s++;
            }
        }
        
        
    }
}
class Solution {
    public int[] applyOperations(int[] nums) {
        int sl=0;
        for(int f=1;f<nums.length;f++){
            if(nums[sl]==nums[f]){
                nums[sl]=nums[f]*2;
                nums[f]=0;
            }

            sl++;
        }

        sl=0;

        for(int f=0;f<nums.length;f++){
            if(nums[f]!=0){
                int t=nums[sl];
                nums[sl]=nums[f];
                nums[f]=t;
            sl++;
            }

        }

        return nums;
    }
}
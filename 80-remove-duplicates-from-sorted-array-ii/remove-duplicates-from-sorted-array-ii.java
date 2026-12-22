class Solution {
    public int removeDuplicates(int[] nums) {
        int sl=0;

        for(int f=0;f<nums.length;f++){
            if(sl<2 || nums[f]!=nums[sl-2]){
                nums[sl++]=nums[f];
            }
        }

        return sl;
    }
}
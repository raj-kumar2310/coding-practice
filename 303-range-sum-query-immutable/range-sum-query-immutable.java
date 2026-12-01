class NumArray {

    int[] arr;
    public NumArray(int[] nums) {
        arr=nums;
        for(int i=1;i<nums.length;i++){
            arr[i]=arr[i]+arr[i-1];
        }
    }
    
    public int sumRange(int l, int r) {
        if(l==0)return arr[r];

        return arr[r]-arr[l-1];
    }
}

/**
 * Your NumArray object will be instantiated and called as such:
 * NumArray obj = new NumArray(nums);
 * int param_1 = obj.sumRange(left,right);
 */
class Solution {
    public int[] twoSum(int[] nums, int tar) {
        // int ans[] = new int[2];

        // for (int i = 0; i < nums.length; i++) {
        //     int need = tar - nums[i];

        //     int an = search(nums, need,i+1);

        //     if (an != -1 && an!=i) {
        //         ans[0]=i+1;
        //         ans[1]=an;
        //         System.out.print(ans[1]);
        //         break;
        //     }

        // }

        int l=0,r=nums.length-1;
        while(l<r){
            int val=nums[l]+nums[r];

            if(val==tar){
                return new int[]{l+1,r+1};
            }else if(val > tar){
                r--;
            }else{
                l++;
            }
        }
                return new int[]{};
        // return ans;

    }

    // static int search(int nums[], int tar,int st) {
    //     int en = nums.length - 1;
    //     while (st <= en) {
    //         int m = st + (en - st) / 2;

    //         if (nums[m] == tar) {
    //             return m+1;
    //         }

    //         if (nums[m] < tar) {
    //             st = m + 1;
    //         } else {
    //             en = m-1;
    //         }
    //     }

    //     return -1;
    // }
}
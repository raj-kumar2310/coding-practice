class Solution {
    public int[] arrayChange(int[] nums, int[][] op) {

        Map<Integer, Integer> map = new HashMap<>();

        for (int k = 0; k < nums.length; k++) {
            map.put(nums[k], k);
        }

        for (int[] a : op) {
            int i = a[0];
            int v = a[1];

            int index=map.get(i);

            nums[index]=v;

            map.remove(i);
            map.put(v,index);

        }

        return nums;
    }
}
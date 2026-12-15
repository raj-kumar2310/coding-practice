class Solution {
    public int subarraySum(int[] nums, int k) {
        int c=0,sum=0;
        Map<Integer,Integer>map=new HashMap<>();
        map.put(0,1);

        for(int i:nums){
            sum+=i;
            c+=map.getOrDefault(sum-k,0);
            map.put(sum,map.getOrDefault(sum,0)+1);
        }

        return c;
    }
}
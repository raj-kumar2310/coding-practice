class Solution {
    public int minimumAverageDifference(int[] nums) {
        long tt=0;
        int n=nums.length;
        for(int i:nums)tt+=i;

        long pre[]=new long[nums.length+1];
        pre[0]=0;

        for(int i=0;i<nums.length;i++){
            pre[i+1]=pre[i]+nums[i];
            // System.out.println(pre[i+1]);
        }

        long rs=0,min=Integer.MAX_VALUE;
        int ans=-1;

        for(int i=0;i<n;i++){
            int d=n-i-1;
            long ravg=(d==0)?0:(tt-pre[i+1])/(n-i-1);
            long lavg=pre[i+1]/(i+1);

            // System.out.println(r/n-i-1);
            long diff=Math.abs(lavg-ravg);

            // System.out.println(diff+" "+ravg+" "+lavg);

            if(min >diff){
                ans=i;
                min=diff;
            }
        }

        return ans;
        
    }
}
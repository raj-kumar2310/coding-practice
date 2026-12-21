class Solution {
    public int numOfSubarrays(int[] arr) {

        int mod=1000000007;

        int e=1,o=0,c=0,tt=0;

        for(int i:arr){
            c+=i;

            if(c%2==1){
                tt=(tt+e)%mod;
                o++;
            }else{
                tt=(tt+o)%mod;
                e++;
            }
        }

        return tt;
        
    }
}
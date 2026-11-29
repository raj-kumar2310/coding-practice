class Solution {
    public int numOfUnplacedFruits(int[] f, int[] b) {
        int n=f.length;
        int unplace=0;

        for(int i:f){
            int u=1;
            for(int j=0;j<n;j++){
                if(i<=b[j]){
                    b[j]=0;
                    u=0;
                    break;
                }
            }

            unplace+=u;
        }

        return unplace;
    }
}
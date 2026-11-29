class Solution {
    public int numOfUnplacedFruits(int[] f, int[] b) {
        int n=f.length;
        int unplace=0;

        for(int i:f){
            boolean u=true;
            for(int j=0;j<n;j++){
                if(i<=b[j]){
                    b[j]=0;
                    u=false;
                    break;
                }
            }

            if(u)unplace++;
        }

        return unplace;
    }
}
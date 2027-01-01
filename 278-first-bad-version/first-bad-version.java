/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int s=1,en=n;
        while(s<en){
            int mid=s+(en-s)/2;

            if(isBadVersion(mid)){
                en=mid;
            }else{
                s=mid+1;
            }
        }
        return s;

        
        
    }
}
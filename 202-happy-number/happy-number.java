class Solution {
    public boolean isHappy(int n) {
        int s=n;
        int f=n;

        do{
            s=sum(s);
            f=sum(sum(f));
        }while(f!=s);

        if(s==1)return true;

        return false;

        
    }

    static int sum(int n){
        int s=0;
        while(n>0){
            int rem=n%10;
            s+=rem*rem;
            n/=10;
        }

        return s;
    }
}
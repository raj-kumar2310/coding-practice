class Solution {
    public String longestPalindrome(String s) {
        int st=0,m=0;

        for(int i=0;i<s.length();i++){
            int l1=fun(s,i,i);
            int l2=fun(s,i,i+1);

            int l=Math.max(l1,l2);

           if(m<l){
            m=l;
            st=i-(l-1)/2;

           } 


        }

        return s.substring(st,st+m);
        
    }
    static int fun(String s,int st,int en){
        while(st>=0 && en<s.length() && s.charAt(st)==s.charAt(en)){
            st--;en++;
        }

        return en-st-1;
    }
}
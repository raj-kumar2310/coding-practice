class Solution {
    public int[] shortestToChar(String s, char c) {
        int[] arr=new int[s.length()];
        Arrays.fill(arr,-1);

        for(int i=0;i<s.length();i++){
            if(s.charAt(i)==c)arr[i]=0;
        }

        for(int i=0;i<s.length();i++){
            int l=-1,r=Integer.MAX_VALUE;
            if(s.charAt(i) != c){
                for(int k=0;k<i;k++){
                    if(arr[k]==0){
                        l=k;
                    }

                }
                for(int j=i+1;j<s.length();j++){

                    if(arr[j]==0){
                        r=j;
                        break;
                    }
                }

            if(l!= -1 && r!= -1){
                arr[i]=Math.min(i-l,r-i);
            }
            else if(l!=-1){
            
                arr[i]=i-l;
            }else{
                
                arr[i]=r-i;
            }

           

            }

        }

        return arr;
    }
}
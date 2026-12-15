class Solution {
    public String reversePrefix(String word, char ch) {
        int i=word.indexOf(ch);
        if(i==-1)return word;



        String s=rever(word.substring(0,i+1))+word.substring(i+1);
        return s;
        
    }
    private String rever(String s){
        char arr[]=s.toCharArray();
        int i=0,j=s.length()-1;

        while(i<j){
            char t=arr[i];
            arr[i]=arr[j];
            arr[j]=t;
            i++;j--;
        }

        return new String(arr);
    }
}
class Solution {
    public String replaceDigits(String s) {
        
        char[] arr=s.toCharArray();

        for(int i=0;i<s.length();i++){
            if(Character.isDigit(arr[i])){

                char c=(char)(arr[i-1]+(arr[i]-'0'));
                arr[i]=c;
            }

        }

        return new String(arr);
    }
}
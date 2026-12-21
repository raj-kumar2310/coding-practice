class Solution {
    public int[] fairCandySwap(int[] al, int[] bo) {
        int a=0,b=0;

        for(int i:al)a+=i;
        for(int i:bo)b+=i;

        int dif=(b-a)/2;

        Set<Integer>s=new HashSet<>();

        for(int i:bo)s.add(i);
        
        for(int i:al){
            if(s.contains(i+dif)){
                return new int[] {i,i+dif};
            }
        }
        
        return new int[] {};
    }
}
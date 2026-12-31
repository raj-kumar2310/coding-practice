class Solution {
    public int[][] intervalIntersection(int[][] f, int[][] s) {
       List<int[]>list=new ArrayList<>();

        int i=0,j=0;
        while(i<f.length && j<s.length){
            int a=Math.max(f[i][0],s[j][0]);
            int b=Math.min(f[i][1],s[j][1]);

            if(a<=b){
                list.add(new int[] {a,b});
            }           

            if(f[i][1] > s[j][1]){
                j++;
            }else{
                i++;
            }


        }

        return list.toArray(new int[list.size()][]);
    }
}
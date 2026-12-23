class Solution {
    public int minimumFlips(int n) {
        String s = Integer.toBinaryString(n);
        int x = s.length();
       /* String rev = new StringBuilder(s).reverse().toString();
        if(s.equals(rev)){
            return 0;
        }
        int res = 0;
        for(int i=0;i<x;i++){
            if(s.charAt(i)!=rev.charAt(i)){
                res++;
            }
        }*/
        int res=0;
        for(int i=0;i<x/2;i++){
            if(s.charAt(i)!=s.charAt(x-i-1)){
                res+=2;
            }
        }
        return res;
    }
}
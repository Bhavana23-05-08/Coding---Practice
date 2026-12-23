class Solution {
    public int minimumFlips(int n) {
        String s = Integer.toBinaryString(n);
        int x = s.length();
        String rev = new StringBuilder(s).reverse().toString();
        if(s.equals(rev)){
            return 0;
        }
        int res = 0;
        for(int i=0;i<x;i++){
            if(s.charAt(i)!=rev.charAt(i)){
                res++;
            }
        }
        return res;
    }
}
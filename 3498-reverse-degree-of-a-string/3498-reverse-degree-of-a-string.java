class Solution {
    public int reverseDegree(String s) {
        int ans=0;
        int[] value = new int[26];
        for(int i=0;i<26;i++){
            value[i] = 26-i;
        }
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            ans += (i+1)*value[ch-'a'];
        }
        return ans;
    }
}
class Solution {
    public boolean isSubsequence(String s, String t) {

        int k=0,i=0;
        boolean x = false;
        while(k<s.length() && i<t.length()){
            char ch = s.charAt(k);
            if(ch==t.charAt(i)){
                k++;
            }
i++;
        }
        return k==s.length();
    }
}
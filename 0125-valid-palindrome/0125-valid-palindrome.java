class Solution {
    public boolean isPalindrome(String s) {
        StringBuilder sb = new StringBuilder(s.length());
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(Character.isLetterOrDigit(ch)){
                sb.append(ch);
            }
        }
        if((sb.toString().toLowerCase()).equals(sb.reverse().toString().toLowerCase())){
            return true;
        }
        return false;
    }
}
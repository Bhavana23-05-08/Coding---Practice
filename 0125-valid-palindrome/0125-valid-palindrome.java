class Solution {
    public boolean isPalindrome(String s) {
        int st = 0;
        int e = s.length()-1;
        while(st<=e){
            char f = s.charAt(st);
            char l = s.charAt(e);
            if(!Character.isLetterOrDigit(f)){
                st++;
            }
            else if(!Character.isLetterOrDigit(l)){
                e--;
            }else{
                if(Character.toLowerCase(f)!=Character.toLowerCase(l)){
                    return false;
                }
                st++;
                e--;
            }
        }
        return true;
    }
}
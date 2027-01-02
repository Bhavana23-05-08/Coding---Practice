class Solution {
    public int lengthOfLastWord(String s) {
        String s1 = s.trim();
        int i= s1.length()-1;
        int count=0;
        if(i==0){
            return 1;
        }
        while(i>=0 && s1.charAt(i)!=' '){
        if((s1.charAt(i)>='a' &&s1.charAt(i)<='z') || (s1.charAt(i)>='A' && s1.charAt(i)<='Z')){
            count++;
            i--;
        }
        }
        return count;
    }
}
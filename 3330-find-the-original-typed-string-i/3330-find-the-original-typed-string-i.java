class Solution {
    public int possibleStringCount(String word) {
        int[] freq = new int[26];
        int sum=1;
        for(int i=1;i<word.length();i++){
            if( word.charAt(i)== word.charAt(i-1)){
                sum++;
            }
           
        }
        
        return sum;
    }
}
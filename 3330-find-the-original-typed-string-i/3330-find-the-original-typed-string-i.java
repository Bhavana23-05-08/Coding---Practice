class Solution {
    public int possibleStringCount(String word) {
        int[] freq = new int[26];
        //freq[word.charAt(0)-'a']++;
        int sum=1;
        int count=0;
        for(int i=1;i<word.length();i++){
            if( word.charAt(i)== word.charAt(i-1)){
                sum++;
            }
           
        }
        
        return sum;
    }
}
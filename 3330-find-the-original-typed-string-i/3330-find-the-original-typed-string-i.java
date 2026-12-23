class Solution {
    public int possibleStringCount(String word) {
        int[] freq = new int[26];
        //freq[word.charAt(0)-'a']++;
        int sum=1;
        int count=0;
        for(int i=1;i<word.length();i++){
            char ch = word.charAt(i);
           char ch1 = word.charAt(i-1);
           if(ch!=ch1){
            continue;
           }
            if(ch1==ch){
                count+=1;
            }
            while(count>0){
                sum++;
                count--;
            }
           
        }
        
        return sum;
    }
}
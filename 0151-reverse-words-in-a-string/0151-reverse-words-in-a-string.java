class Solution {
    public String reverseWords(String s) {
       String[] words = s.split("\\s+");
       for(int i=0;i<words.length;i++){
        words[i]= words[i].trim();
       }
       StringBuilder sb = new StringBuilder();
       for(int i=words.length-1;i>=0;i--){
        sb.append(words[i]+" ");
       }
       return sb.toString().trim();
    }
}
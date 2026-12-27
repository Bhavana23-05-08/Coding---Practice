class Solution {
    public String reverseWords(String s) {
       String[] words = s.trim().split("\\s+");
       //StringBuilder sb = new StringBuilder();
       String out="";
       for(int i=words.length-1;i>0;i--){
        //sb.append(words[i]+" ");
            out+=words[i]+" ";
       }
       //return sb.toString().trim();
       return out+words[0];
    }
}
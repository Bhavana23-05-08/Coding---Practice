class Solution {
    public String reverseVowels(String s) {
       char[] vowels = new char[s.length()];
       int k=0;
       for(int i=0;i<s.length();i++){
        char ch = s.charAt(i);
        if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'|| ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U'){
            vowels[k++]= ch;
        }
       }
       StringBuilder sb = new StringBuilder(s);
       for(int i=0;i<s.length();i++){
        char ch = s.charAt(i);
        if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'|| ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U' && k>=0){
            sb.deleteCharAt(i);
           // if(i==0){
            sb.insert(i,vowels[--k]);
           // k--;
           // }else{
              // sb.insert(i,vowels[--k]);
               //k--;
          //  }
        }
       }
        return sb.toString();
    }
}
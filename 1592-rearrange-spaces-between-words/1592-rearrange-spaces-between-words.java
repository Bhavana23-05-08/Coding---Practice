class Solution {
    public String reorderSpaces(String text) {
       // String text1 = text;
       /* int mCount = 0;
        for(int i=0;i<text1.length;i++){
            int count=0;
            char ch = text1.charAt(i);
            if(ch>='a' && ch<='z'){
                count =0;
            }else{
                count++;
                if(count>mCount){
                    mCount= count;
                }
        }
        StringBuilder sb = new StringBuilder(text1);
        int len = sb.length();
        int count=0;
        for(int i=0;i<len;i++){
            char ch = sb.charAt(i);
           // int count = 0;
             if(ch==' '){
                count++;
            }
             if(count<mCount){
                while(count==mCount){
                    sb.inser(i,' ');
                    count++;
                    len++;
                }
            }
            if(ch>='a' && ch<='z'){
                continue;
                count=0;
            }
        }
        return sb.toString();*/
        int totSpaces = 0;
        for(int i=0;i<text.length();i++){
            if(text.charAt(i)==' '){
                totSpaces++;
            }
        } 
        String[] words = text.trim().split("\\s+");
        int wordCount = words.length;
        if(wordCount == 1){
            return words[0]+" ".repeat(totSpaces);
        }
        int spacesBetween = totSpaces /(wordCount-1);
        int extraSpaces = totSpaces % (wordCount-1);
        String gap = " ".repeat(spacesBetween);
        String tail = " ".repeat(extraSpaces);
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<wordCount;i++){
            sb.append(words[i]);
            if(i<wordCount-1){
                sb.append(gap);
            }

        }
        sb.append(tail);
        return sb.toString();

    }
}
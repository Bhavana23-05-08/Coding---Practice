class Solution {
    public String longestCommonPrefix(String[] strs) {
        int n = strs.length;
        StringBuilder sb = new StringBuilder();
        int x=Integer.MAX_VALUE;
        for(int i=0;i<n;i++){
            int t = strs[i].length();
            if(t<x){
                x=t;
            }
        }
        for(int i=0;i<x;i++){
            if(n>=1){
                char ch = strs[0].charAt(i);
                int flag=1;
                for(int j=1;j<n;j++){
                    if(ch!=strs[j].charAt(i)){
                        flag = 0;
                    }
                }
                if(flag == 1){
                    sb.append(ch);
                }else{
                    return sb.toString();
                }
            }else{
                return "";
            }
        }
        return sb.toString();
    }
}
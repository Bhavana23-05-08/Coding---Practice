class Solution {
    public String convertToTitle(int columnNumber) {
        StringBuilder sb = new StringBuilder();
        int x = columnNumber;
        while(x!=0){
            int val = (x-1)%26;
            char ch = (char)val;
            sb.append((char)(ch+'A'));
            x = (x-1)/26;
        }
        return sb.reverse().toString();
    }
}
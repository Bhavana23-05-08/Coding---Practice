class Solution {
    public int lengthOfLongestSubstring(String s) {
    //int freq[] = new int[256];
    boolean visited[] = new boolean[256];
    //int mC=Integer.MIN_VALUE;
    int maxLength=0;
    int left=0;
    for(int i=0;i<s.length();i++){
        char ch = s.charAt(i);
        while(visited[ch]){
            visited[s.charAt(left)] = false;
            left++;
        }
        visited[ch]=true;
        maxLength = Math.max(maxLength, i-left+1);
    }
       // freq[ch]++;
        return maxLength;
    }
    //return mC;
}
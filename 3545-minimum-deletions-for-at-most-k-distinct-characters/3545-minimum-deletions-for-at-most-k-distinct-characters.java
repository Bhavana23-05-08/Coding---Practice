class Solution {
    public int minDeletion(String s, int k) {
        if(k>s.length()){
            return 0;
        }
        int[] freq = new int[26];
        int count = 0;
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            freq[ch-'a']++;
        }
        for(int val: freq){
            if(val>0){
                count++;
            }
        }
        if(count<=k){
            return 0;
        }
       int[] freq1 = new int[count];
        int x=0;
        for(int num:freq){
            if(num!=0){
                freq1[x++]=num;
            }
        }
        Arrays.sort(freq1);
        int res = 0;
        int p= 0;
        while(count!=k){
            res += freq1[p++];
            count--;
        }
        return res;
        /*APP2
        int res=0;
        int p=0;
        Arrays.sort(freq);
        while(count>k){
            if(freq[p]>0){
            res += freq[p];
            count--;
            }
            p++;
        }
        return res;*/
    }
}
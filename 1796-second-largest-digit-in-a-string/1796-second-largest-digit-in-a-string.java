class Solution {
    public int secondHighest(String s) {
        //char[] chars=s.toCharArray();
        int[] arr = new int[s.length()];
        int k=0;
        for(char ch:s.toCharArray()){
            if(ch>='0' && ch<='9'){
                arr[k++] = Character.getNumericValue(ch);
            }
        }
        if(k==0){
            return -1;
        }
        Arrays.sort(arr,0,k);
        int res = -1;
        int lar = arr[k-1];
        for(int i=k-2;i>=0;i--){
            if(arr[i]<lar){
                res=arr[i];
                break;
            }
        }
        return res;
    }
}
class Solution {
    public List<Integer> getRow(int row){
        List<Integer> temp = new ArrayList<>();
        int ans = 1;
        temp.add(ans);
        for(int col=1;col<row;col++){
            ans = ans*(row-col);
            ans /= col;
            temp.add(ans);
        }
        return temp;
    }
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> res = new ArrayList<>();
        for(int i=0;i<numRows;i++){
            res.add(getRow(i+1));
        }
        return res;
    }
}
class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> res = new ArrayList<>();
        Map<Integer,Integer> count = new HashMap<>();
        for(int i=0;i<bulbs.size();i++){
            int num = bulbs.get(i);
            count.put(num,count.getOrDefault(num,0)+1);
        }
        for(Map.Entry<Integer,Integer> entry:count.entrySet()){
            int num = entry.getKey();
            int c = entry.getValue();
            if(c%2!=0){
                res.add(num);
            }
        }
        Collections.sort(res);
        return res;
    }
}
class Solution {
    public int findLHS(int[] nums) {
        HashMap<Integer,Integer>map=new HashMap<>();
        int len=0;
        int maxlen=0;
        for(int num:nums){
            map.put(num,map.getOrDefault(num,0)+1);
        }
        for(int num:map.keySet()){
            if(map.containsKey(num+1)){
                len=map.get(num)+map.get(num+1);
                maxlen=Math.max(len,maxlen);
            }
        }
        return maxlen;
        
    }
}
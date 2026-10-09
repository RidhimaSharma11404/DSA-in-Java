class Solution {
    public boolean areOccurrencesEqual(String s) {
        int n=s.length();
        HashMap<Character, Integer>map=new HashMap<>();
        for (char ch : s.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        int target=map.get(s.charAt(0));
        for(int freq:map.values()){
            if(freq!=target){
                return false;
            }
        } 
        return true; 
    }
}
class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        int n=nums.length;
        HashMap<Integer,Integer>hp=new HashMap<>();
        int prefix=0;
        int count=0;
        hp.put(0, 1);
        for(int i=0;i<n;i++){
            prefix+=nums[i];
            int rem=prefix %k;
            if(rem<0){
                rem+=k;
            }
            if (rem < 0) {
                rem += k;
            }

            if (hp.containsKey(rem)) {
                count += hp.get(rem);
            }

            hp.put(rem, hp.getOrDefault(rem, 0) + 1);
        }

        return count;
    }
}
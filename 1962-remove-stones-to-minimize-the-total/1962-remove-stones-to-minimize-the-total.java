class Solution {
    public int minStoneSum(int[] piles, int k) {
        int n=piles.length;
        PriorityQueue<Integer>pq=new PriorityQueue<>(Collections.reverseOrder());
        for(int num:piles){
            pq.add(num);
        }
        for(int i=0;i<k;i++){
            int max=pq.poll();
            max=max-max/2;
            pq.add(max);
        }
        int sum=0;
        while(!pq.isEmpty()){
            sum+=pq.poll();
        }
        return sum;
    }
}
class Solution {
    public int minimumCost(int[] cost) {
        int n=cost.length;
        int cost1=0;
        int count=0;
        Arrays.sort(cost);
        for(int i=n-1;i>=0;i--){
            count++;
            if(count==3){
                count=0;
                continue;
            }
            cost1+=cost[i];

            
        }
        return cost1;

        
    }
}
class Solution {
    public int maxAbsoluteSum(int[] arr) {
        int n=arr.length;
        int msum=0;
        int minsum=0;
        int currp=0;
        int currn=0;
        for(int num:arr){
            currp+=num;
            msum=Math.max(msum,currp);
            if(currp<0){
                currp=0;
            }
        }   
        for(int num:arr){
            currn+=num;
            minsum=Math.min(minsum,currn);
            if(currn>0){
                currn=0;
            }
        }
        return Math.max(msum,Math.abs(minsum));   
    }
}
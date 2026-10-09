class Solution {
    public int[] runningSum(int[] arr) {
        int n=arr.length-1;
        
        for(int i=1;i<=n;i++){
            arr[i]=arr[i]+arr[i-1];
        }
        return arr;
        
        
    }
}
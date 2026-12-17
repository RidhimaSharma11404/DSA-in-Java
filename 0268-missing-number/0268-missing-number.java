class Solution {
    public int missingNumber(int[] arr) {
        int n=arr.length;
        int sum=0;
        for(int i=0;i<=n;i++){
            sum+=i;
        }
        int missing=0;
        int sum2=0;
        for(int i=0;i<arr.length;i++){
            sum2+=arr[i];

        }
        missing=sum-sum2;
        return missing;
        
    }
}
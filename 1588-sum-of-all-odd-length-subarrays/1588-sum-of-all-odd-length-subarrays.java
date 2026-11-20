class Solution {
    public int sumOddLengthSubarrays(int[] arr) {
        int n=arr.length;
        int left=0;
        int sum=0;
        int length=0;
        for(int i=0;i<n;i++){
            for(int j=i;j<n;j++){
                length=j-i+1;
                if(length%2==1){
                    for(int k=i;k<=j;k++){
                        sum+=arr[k];
                    }
                }

            }
        }
        return sum;
    }
}
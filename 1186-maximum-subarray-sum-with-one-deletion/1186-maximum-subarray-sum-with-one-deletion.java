class Solution {
    public int maximumSum(int[] arr) {
        int n=arr.length;
        int no=arr[0];
        int one=0;
        int ans=arr[0];
        for(int i=1;i<arr.length;i++){
            one=Math.max(no,one+arr[i]);
            no=Math.max(arr[i],no+arr[i]);
            ans=Math.max(ans,Math.max(no,one));

        }
        return ans;
        
    }
}
class Solution {
    public int removeDuplicates(int[] arr) {
        int i=0;
        int n=arr.length;
        for(int j=0;j<n;j++){
            if(arr[i]!=arr[j]){
                
                i++;
                arr[i]=arr[j];
            }
        }
        return i+1;
        
    }
}
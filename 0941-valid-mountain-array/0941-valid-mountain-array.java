class Solution {
    public boolean validMountainArray(int[] arr) {
        int n=arr.length;
        if(arr.length<=2){
            return false;
        }
        


        int left = 0;
        int right = arr.length-1;
        while (left+1 < arr.length  && arr[left] < arr[left+1] ){
            left++;
        }
        while(right-1 >= 0 && arr[right] < arr[right-1]){
            right--;
        }
        if(left == right && left != 0 && right != arr.length - 1){
            return true;
        }
        return false;
        
        
        
    }
}
import java.util.*;
class Solution {
    public int minMoves(int[] nums) {
        int n=nums.length;
        Arrays.sort(nums);
        int max=nums[0];
        int count=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]>max){
                max=nums[i];
            }
        }
        for(int i=0;i<nums.length;i++){
            
            if(nums[i]<max){
                count+=max-nums[i];

            }


        }
        return count;
        
    }
}
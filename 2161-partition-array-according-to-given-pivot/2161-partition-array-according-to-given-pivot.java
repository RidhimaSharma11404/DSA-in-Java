class Solution {
    public int[] pivotArray(int[] nums, int pivot) {

        int[] ans = new int[nums.length];
        int index = 0;

        // Put smaller elements
        for(int i = 0; i < nums.length; i++) {
            if(nums[i] < pivot) {
                ans[index] = nums[i];
                index++;
            }
        }

        // Put equal elements
        for(int i = 0; i < nums.length; i++) {
            if(nums[i] == pivot) {
                ans[index] = nums[i];
                index++;
            }
        }

        // Put greater elements
        for(int i = 0; i < nums.length; i++) {
            if(nums[i] > pivot) {
                ans[index] = nums[i];
                index++;
            }
        }

        return ans;
    }
}
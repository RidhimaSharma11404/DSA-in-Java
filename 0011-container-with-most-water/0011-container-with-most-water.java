class Solution {
    public int maxArea(int[] height) {
        int left=0;
        int right=height.length-1;
        int area=0;
        int max=0;
        while(left<=right){
            int length=Math.min(height[left],height[right]);
            int breadth=right-left;
            area=length*breadth;
            if(area>max){
                max=Math.max(max,area);
            }
            if(height[left]>height[right]){
                right--;

            }else{
                left++;
            }

        }
        return max;
        
    }
}
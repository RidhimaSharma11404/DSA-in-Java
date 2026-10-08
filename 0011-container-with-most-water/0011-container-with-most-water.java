class Solution {
    public int maxArea(int[] height) {
        int left=0;
        int right=height.length-1;
        
        int maxarea=0;
        while(left<right){
            
            int length=Math.min(height[left],height[right]);
            int breadth=right-left;
            int area=length*breadth;
            if(area>maxarea){
                maxarea=area;
            }
            if(height[left]>height[right]){
                right--;
            }else{
                left++;
            }
            

        }
        return maxarea;
    }
}
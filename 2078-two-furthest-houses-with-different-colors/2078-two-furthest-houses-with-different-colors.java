class Solution {
    public int maxDistance(int[] colors) {
        int n = colors.length;
        int maxDist = 0;
        
        // Compare every house with the last house
        for (int i = 0; i < n; i++) {
            if (colors[i] != colors[n - 1]) {
                maxDist = Math.max(maxDist, (n - 1) - i);
                break; // The first one we find from the left will give the max distance with the end
            }
        }
        
        // Compare every house with the first house
        for (int i = n - 1; i >= 0; i--) {
            if (colors[i] != colors[0]) {
                maxDist = Math.max(maxDist, i);
                break; // The first one we find from the right will give the max distance with the start
            }
        }
        
        return maxDist;
    }
}
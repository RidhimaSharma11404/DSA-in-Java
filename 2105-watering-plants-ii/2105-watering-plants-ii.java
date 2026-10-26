
class Solution {
    public int minimumRefill(int[] plants, int capacityA, int capacityB) {
        int n = plants.length;
        int left = 0;
        int right = plants.length - 1;
        int add = capacityA;
        int add2 = capacityB;
        int refil = 0;

        while (left < right) {

            // CHANGE 1: Alice — check refill BEFORE watering
            if (add < plants[left]) {
                refil++;
                add = capacityA;
            }
            add -= plants[left];
            left++;

            // CHANGE 2: Bob — use add2, not add
            if (add2 < plants[right]) {
                refil++;
                add2 = capacityB;
            }
            add2 -= plants[right];
            right--;
        }

        // CHANGE 3: Handle the middle plant
        if (left == right && Math.max(add, add2) < plants[left]) {
            refil++;
        }

        return refil;
    }
}

class Solution {
    public int countPoints(String rings) {
        int n = rings.length();

        HashSet<Character>[] rods = new HashSet[10];

        // 1. Initialize every HashSet
        for(int i = 0; i < 10; i++) {
            rods[i] = new HashSet<>();
        }

        // 2. Store colours
        for(int i = 0; i < n; i += 2) {
            char color = rings.charAt(i);
            int rod = rings.charAt(i + 1) - '0';

            rods[rod].add(color);
        }

        // 3. Count rods having all 3 colours
        int count = 0;

        for(int i = 0; i < 10; i++) {
            if(rods[i].size() == 3) {
                count++;
            }
        }

        return count;
    }
}
class Solution {
    public int bestClosingTime(String customers) {
        int n = customers.length();

        int[] prefix = new int[n + 1];
        int[] suffix = new int[n + 1];

        // N before closing
        for(int i = 1; i <= n; i++){
            prefix[i] = prefix[i - 1];

            if(customers.charAt(i - 1) == 'N'){
                prefix[i]++;
            }
        }

        // Y from closing onwards
        for(int i = n - 1; i >= 0; i--){
            suffix[i] = suffix[i + 1];

            if(customers.charAt(i) == 'Y'){
                suffix[i]++;
            }
        }

        int minPenalty = Integer.MAX_VALUE;
        int answer = 0;

        for(int i = 0; i <= n; i++){
            int penalty = prefix[i] + suffix[i];

            if(penalty < minPenalty){
                minPenalty = penalty;
                answer = i;
            }
        }

        return answer;
    }
}
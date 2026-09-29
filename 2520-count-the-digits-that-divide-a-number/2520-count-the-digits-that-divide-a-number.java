class Solution {
    public int countDigits(int num) {
        int temp = num;
        int count = 0;
        
        while (temp > 0) {
            int last = temp % 10;
            // Ensure last is non-zero before taking modulo
            if (last != 0 && num % last == 0) {
                count++;
            }
            temp /= 10; // Decrement temp to make progress toward loop termination
        }
        
        return count;
    }
}
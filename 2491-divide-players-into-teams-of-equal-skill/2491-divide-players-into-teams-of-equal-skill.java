class Solution {
    public long dividePlayers(int[] skill) {
        Arrays.sort(skill);
        int n=skill.length;
        int left=0;
        int right=n-1;
        int total=0;
        int mul=0;
        long sum=0;
        for(int i=0;i<n;i++){
            total+=skill[i];
        }
        int k=total/(n/2);
        while(left<right){
            if(skill[left]+skill[right]==k){
                mul=left*right;
                sum += (long) skill[left] * skill[right];
                left++;
                right--;
                


            }else {
                return -1;
            }
        }
        return sum;
    }
}
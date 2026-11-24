class Solution {
    public List<List<Integer>> kSmallestPairs(int[] nums1, int[] nums2, int k) {

        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> (nums1[a[0]] + nums2[a[1]]) -
                      (nums1[b[0]] + nums2[b[1]])
        );

        List<List<Integer>> ans = new ArrayList<>();

        for(int i=0;i<Math.min(nums1.length,k);i++){
            pq.add(new int[]{i,0});
        }
        for(int count=1;count<=k && (!pq.isEmpty());count++){
            int []curr=pq.poll();
            int row=curr[0];
            int col=curr[1];
            ans.add(Arrays.asList(nums1[row], nums2[col]));
            if(col+1<nums2.length){
                pq.add(new int[]{row,col+1});
            }
        }
        return ans;
    }

}
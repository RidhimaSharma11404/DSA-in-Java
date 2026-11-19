class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>>arr=new ArrayList<>();
        for(int n=0;n<numRows;n++){
            ArrayList<Integer>row=new ArrayList<>();
            long val=1;
            for(int k=0;k<=n;k++){
                row.add((int)val);
                val=val*(n-k)/(k+1);
            }
            arr.add(row);
        }
        return arr;
        
        
    }
}
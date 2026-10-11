class Solution {
    public String minRemoveToMakeValid(String s) {
        StringBuilder ans=new StringBuilder();
        Stack<Integer>st=new Stack<>();
        char []arr=s.toCharArray();
        for(int i=0;i<arr.length;i++){
            if(arr[i]=='('){
                st.push(i);
            }else if(arr[i]==')'){
                if(!st.isEmpty()){
                    st.pop();
                }else{
                    arr[i]='#';
                }
            }
        }
        while(!st.isEmpty()){
            arr[st.pop()]='#';
        }
      
        for(char ch:arr){
            if(ch!='#'){
                ans.append(ch);
            }
        }
        return ans.toString();
        
    }
}
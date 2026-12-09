class Solution {
    public int minAddToMakeValid(String s) {
        Deque<Character> st=new ArrayDeque<>();
        int count=0;
        for(char ch: s.toCharArray()){
            if(ch=='('){
                st.push(ch);

            }
            else{
               if(!st.isEmpty()){
                st.pop();
               }
               else{
                count++;
               }
            }
            
        }
        return count+st.size();
    }
}
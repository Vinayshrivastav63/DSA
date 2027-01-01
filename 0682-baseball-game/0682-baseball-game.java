class Solution {
    public int calPoints(String[] sr) {
        int n = sr.length;
        Stack<Integer> st = new Stack<>();
        for(int i = 0; i < n; i++){
            String s = sr[i];
            if(s.equals("C")){
                st.pop();
            }else if(s.equals("D")){
                st.push(2 * st.peek());
            }else if(s.equals("+")){
                int top = st.pop();
                int sum = top + st.peek();
                st.push(top);
                st.push(sum);

            }else{
                st.push(Integer.parseInt(s));
            }
        }
        int sum = 0;
        while(!st.isEmpty()){
            sum += st.pop();
        }
        return sum;

        
    }
}
class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> st=new Stack<>();
        for(String a:operations){
            if(a.equals("+")){
                int top=st.pop();
                int ne=top+st.peek();
            st.push(top);
            st.push(ne);
            }
            else if(a.equals("D"))
            st.push(2*st.peek());

            else if(a.equals("C"))
            st.pop();

            else
            st.push(Integer.parseInt(a));
        }
        int sum=0;
        for(int score:st){
            sum+=score;
        }
        return sum;
    }
}
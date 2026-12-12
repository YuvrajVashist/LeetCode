class Solution {
    public String removeKdigits(String num, int k) {
        Stack<Integer> st = new Stack<>();
        for (int i = 0; i < num.length(); i++) {
            int d = num.charAt(i) - '0';
            if (st.isEmpty() && d == 0) {
                continue;
            } else {
                while (!st.isEmpty() && k > 0 && d < st.peek()) {
                    st.pop();
                    k--;
                }
                st.push(d);
            }

        }

        while(k>0 && !st.isEmpty()){
            k--;
            st.pop();
        }
        StringBuilder sb = new StringBuilder();
        while (!st.isEmpty()) {
            sb.append(st.peek());
            st.pop();
        }
       
       //remove leading 0
       StringBuilder rev = sb.reverse();
       int i =0;
       while(i<rev.length() && rev.charAt(i)=='0'){
        i++;
       }
       String ans = rev.substring(i);
       if(ans.length()==0){
        return "0";

       }
       return ans;
    }
}
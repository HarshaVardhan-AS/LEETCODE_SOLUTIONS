class Solution {
    public boolean isValid(String s) {
        ArrayDeque<Character> st = new ArrayDeque<>();
        int n = s.length();
        int i;
        boolean isval = true;
        for(i = 0; i<n; i++){
            char c = s.charAt(i);
            if(c == '(' || c == '{' || c == '[')
            st.push(c);
            else{
                if(st.isEmpty())
                {
                    return false;
                }
                if(c == ')' && st.peek() == '(')
                st.pop();
                else if(c == '}' && st.peek() == '{')
                st.pop();
                else if(c == ']' && st.peek() == '[')
                st.pop();
                else{
                    isval = false;
                    break;
                }
            }
        }
        if(!st.isEmpty())
        isval = false;
        return isval;
    }
}
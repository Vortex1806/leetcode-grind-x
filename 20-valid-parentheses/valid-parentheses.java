class Solution {
    public boolean isValid(String s) {
        String x = s;
        ArrayDeque<Character> st = new ArrayDeque<>();
        for(int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if(ch == '{' || ch == '(' || ch == '[') {
                st.push(ch);
            } else {
                if(st.isEmpty()) return false;
                char top = st.pop();
                if(top == '{' && ch != '}') return false;
                if(top == '(' && ch != ')') return false;
                if(top == '[' && ch != ']') return false;
            }
        }
        if(!st.isEmpty()) return false;
        return true;
    }
}
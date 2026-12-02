class Solution {
    public String simplifyPath(String path) {
        String parts[] = path.split("/");
        ArrayDeque<String> st = new ArrayDeque<>();
        for(int i = 0; i < parts.length; i++) {
            if(parts[i].isEmpty() || parts[i].equals(".")) {
                continue;
            } else if(parts[i].equals("..")) {
                if(!st.isEmpty())st.removeLast();
            } else {
                st.addLast("/"+parts[i]);
            }
        }
        return st.isEmpty() ? "/" : String.join("", st);
    }
}
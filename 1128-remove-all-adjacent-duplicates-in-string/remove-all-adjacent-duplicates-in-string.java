class Solution {
    public String removeDuplicates(String s) {
        StringBuilder sb = new StringBuilder();
        for(int i=0; i < s.length(); i++) {
            char ch = s.charAt(i);
            int len = sb.length();
            if(!sb.isEmpty() && sb.charAt(len-1) == ch) {
                sb.deleteCharAt(len-1);
            } else {
                sb.append(ch);
            }
        }
        return sb.toString();
        
    }
}
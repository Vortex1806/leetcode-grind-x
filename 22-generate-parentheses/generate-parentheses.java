class Solution {
    public void generateAllCombinations(int o, int c, StringBuilder current, List<String> result) {
        if(o == 0 && c == 0) {
            result.add(new String(current.toString()));
            return;
        }
        if(o < 0 || c < 0) return;
        if(o > 0) {
            current.append('(');
            generateAllCombinations(o-1, c, current, result);
            current.deleteCharAt(current.length()-1);
        }

        if(c > o) {
            current.append(')');
            generateAllCombinations(o, c-1, current, result);
            current.deleteCharAt(current.length()-1);
        }
    }


    public List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();
        int o = n;
        int c = n;
        generateAllCombinations(o, c, new StringBuilder(), result);
        return result;
    }
}
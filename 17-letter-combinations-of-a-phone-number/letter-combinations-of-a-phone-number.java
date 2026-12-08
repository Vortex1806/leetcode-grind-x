class Solution {
    Map<Character, List<Character>> phoneList = new HashMap<>();
    private void initMap() {
        phoneList.put('2', List.of('a', 'b', 'c'));
        phoneList.put('3', List.of('d', 'e', 'f'));
        phoneList.put('4', List.of('g', 'h', 'i'));
        phoneList.put('5', List.of('j', 'k', 'l'));
        phoneList.put('6', List.of('m', 'n', 'o'));
        phoneList.put('7', List.of('p', 'q', 'r', 's'));
        phoneList.put('8', List.of('t', 'u', 'v'));
        phoneList.put('9', List.of('w', 'x', 'y', 'z'));
    }

    public void generateAllCombinations(int ind, String digits, StringBuilder current, List<String> result) {
        
        if(ind == digits.length()) {
            result.add(new String(current.toString()));
            return;
        }
        for(int i = 0; i < phoneList.get(digits.charAt(ind)).size(); i++) {
            current.append(phoneList.get(digits.charAt(ind)).get(i));
            generateAllCombinations(ind+1, digits, current, result);
            current.deleteCharAt(current.length() - 1);
        }
    }
    public List<String> letterCombinations(String digits) {
        List<String> result = new ArrayList<>();
        initMap();
        generateAllCombinations(0, digits, new StringBuilder(), result);
        return result;
    }
}
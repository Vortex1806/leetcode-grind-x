class Solution {
    private void getAllPalindromes(int ind, String s, List<String> path, List<List<String>> result) {
        if(ind == s.length()) {
            result.add(new ArrayList<>(path));
        }
        for(int i = ind; i < s.length(); i++) {
            if(isPalindrome(s, ind, i)) {
                path.add(s.substring(ind, i+1));
                getAllPalindromes(i+1, s, path, result);
                path.remove(path.size()-1);
            }
        }
    }

    private boolean isPalindrome(String s, int i, int j) {
        while(i < j) {
            if(s.charAt(i) != s.charAt(j))return false;
            i++;
            j--;
        }
        return true;
    }

    public List<List<String>> partition(String s) {
        List<List<String>> result = new ArrayList<>();
        List<String> path = new ArrayList<>();
        getAllPalindromes(0, s, path, result);
        return result;
    }
}
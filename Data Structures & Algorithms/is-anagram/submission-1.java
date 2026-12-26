class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() == 0 || s.length() != t.length()) {
            return false;
        }
        int j = 0;
        HashMap<Character, Integer> sm = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            j = sm.getOrDefault(s.charAt(i), 0);
            sm.put(s.charAt(i), j + 1);
        }
        j = 0;
        for (int i = 0; i < t.length(); i++) {
            j = sm.getOrDefault(t.charAt(i), 0);
            sm.put(t.charAt(i), j - 1);
        }
        for (Integer count : sm.values()) {
            if (count != 0) {
                return false;
            }
        }
        return true;
    }
}

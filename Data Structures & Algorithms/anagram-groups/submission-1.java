class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> ans = new ArrayList<>();
        HashMap<String, List<String>> hm = new HashMap<>();
        for (int i = 0; i < strs.length; i++) {
            char[] chars = strs[i].toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);
            List<String> list = hm.getOrDefault(key, new ArrayList<>());
            list.add(strs[i]);
            hm.put(key, list);
        }
        for (List i : hm.values()) {
            ans.add(i);
        }
        return ans;
    }
}

class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> groupBySize = new HashMap<>();
    
        for(String str : strs) {
            int[] count = new int[26];
            char[] c = str.toCharArray();
            for(int i = 0; i < c.length; i++) {
                count[c[i] - 'a']++;
            }
            String key = Arrays.toString(count);
            groupBySize.putIfAbsent(key, new ArrayList<>());
            groupBySize.get(key).add(str);
        }
           
        return new ArrayList<>(groupBySize.values());
    }

}

class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        Map<String, List<String>> groupByKey = new HashMap<>();
    

        for(String str : strs) {

            char[] key = new char[128];

            for(int i = 0; i < str.length(); i++) {
                key[str.charAt(i)]++;
            }

            StringBuilder sortedStr = new StringBuilder(str.length());
            
            for(int j = 0; j < key.length; j++) {
                while(key[j] > 0) {
                    sortedStr.append((char) j);
                    key[j]--;
                }
            }

            groupByKey.computeIfAbsent(sortedStr.toString(), k -> new ArrayList<>()).add(str);

        }

        return new ArrayList<>(groupByKey.values());
        
    }
}
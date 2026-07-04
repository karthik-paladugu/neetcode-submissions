class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) return false;
        Map<Character, Integer> sCount = new HashMap<>();
        for(int i = 0; i<= s.length()-1; i++){
            if(sCount.containsKey(s.charAt(i))) {
                sCount.put(s.charAt(i), sCount.get(s.charAt(i)) + 1);
            } else {
                sCount.put(s.charAt(i), 1);
            }
        }

         for(int i = 0; i<= t.length()-1; i++){
            if(sCount.containsKey(t.charAt(i))) {
                int count = sCount.get(t.charAt(i)) - 1;
                if(count != 0)
                    sCount.put(t.charAt(i), count);
                else
                    sCount.remove(t.charAt(i));
            } else {
                sCount.put(t.charAt(i), 1);
            }
    }
    if(sCount.size()==0)
    return true;
    else return false;
    }
}

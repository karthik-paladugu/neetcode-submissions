class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        Map<Integer, Integer> numsCount = new HashMap<>();

        for(int num : nums) {
            if(numsCount.get(num) != null)
                numsCount.put(num, numsCount.get(num) + 1); 
            else
                numsCount.put(num, 1);
        }

        return numsCount.entrySet()
            .stream()
            .sorted(Collections.reverseOrder(Map.Entry.comparingByValue()))
            .limit(k)
            .mapToInt(Map.Entry::getKey)
            .toArray();
    }
}
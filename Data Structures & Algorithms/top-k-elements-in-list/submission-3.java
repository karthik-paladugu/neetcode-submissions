class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> numsCount = new HashMap<>();
        for (int num : nums) {
            numsCount.put(num, numsCount.getOrDefault(num, 0) + 1);
        }

        Map<Integer, List<Integer>> buckets = new HashMap<>();
        for (Map.Entry<Integer, Integer> entry : numsCount.entrySet()) {
            buckets.computeIfAbsent(entry.getValue(), x -> new ArrayList<>())
                   .add(entry.getKey());
        }

        int[] result = new int[k];
        int index = 0;
        for (int i = nums.length; i > 0 && index < k; i--) {
            if (buckets.containsKey(i)) {
                for (int eachBucketNum : buckets.get(i)) {
                    if (index == k) {
                        break;
                    }
                    result[index] = eachBucketNum;
                    index++;
                }
            }
        }
        return result;
    }
}

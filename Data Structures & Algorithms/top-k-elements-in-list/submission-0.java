class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int[] result = new int[k];
        Map<Integer, Integer> countNum = new HashMap<>();
        for(int i = 0; i < nums.length; i++) {
            if(i == nums.length-1) continue;
            if(nums[i] == nums[i+1]) {
             if(!countNum.containsKey(nums[i])) {
                countNum.put(nums[i], 1);
             } else {
                countNum.put(nums[i], countNum.get(nums[i])+1);
             }
            }
        }
        for(int j = 0; j < countNum.keySet().size() && j < k; j++) {
            result[j] = new ArrayList<>(countNum.keySet()).get(j);
        }
        return result;
    }
}

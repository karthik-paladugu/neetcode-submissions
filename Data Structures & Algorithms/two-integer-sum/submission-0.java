class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> numIndexMap = new HashMap<>();
        for(int i = 0; i < nums.length; i++){
            int diff = target - nums[i];
            if(numIndexMap.containsKey(diff)) {
                return new int[]{numIndexMap.get(diff), i};
            }
                numIndexMap.put(nums[i], i);
        }
        return new int[]{};
    }
}

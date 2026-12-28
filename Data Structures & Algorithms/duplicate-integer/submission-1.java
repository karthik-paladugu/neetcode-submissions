class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> unique = new HashSet<>();
        for (int i = 0; i < nums.length - 1; i++) {
            if (!unique.add(nums[i])) {
                return true;
            }
        }
    }
}
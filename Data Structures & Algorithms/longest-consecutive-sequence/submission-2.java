class Solution {
    public int longestConsecutive(int[] nums) {

        Set<Integer> numSet = new HashSet<>();
        for (int num : nums) {
            numSet.add(num);
        }      
        if(numSet.isEmpty())
            return 0;
        
        int longestSeqSize = 0;
        List<Integer> result = new ArrayList<>();
        for(int num : nums) {
            if (!numSet.contains(num - 1)) {
                int newLongestSeq = 1;
                while(numSet.contains(num + longestSeqSize)) {
                    newLongestSeq++;
                }
                if(longestSeqSize < newLongestSeq)
                    longestSeqSize = newLongestSeq; 
            }
        }

        return longestSeqSize;

    }
}

class Solution {
    public int longestConsecutive(int[] nums) {

        Set<Integer> numSet = new HashSet<>();
        for (int num : nums) {
            numSet.add(num);
        }      
        if(numSet.isEmpty())
            return 0;
        
        int longestSeqSize = 0;
        for(int num : numSet) {
            if (!numSet.contains(num - 1)) {
                int newLongestSeq = 1;
                while(numSet.contains(num + newLongestSeq)) {
                    newLongestSeq++;
                }
                if(longestSeqSize < newLongestSeq)
                    longestSeqSize = newLongestSeq; 
            }
        }

        return longestSeqSize;

    }
}

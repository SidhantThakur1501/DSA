class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums == null || nums.length == 0) return 0 ;

        Set<Integer> numsSet = new HashSet<>();
        for(int num : nums){
            numsSet.add(num);
        }
        int longestStreak = 0 ;
        for(int num : numsSet){
            if(!numsSet.contains(num -1)){
                int currentNum = num ; 
                int currentStreak = 1 ;

                while(numsSet.contains(currentNum + 1)){
                    currentNum += 1 ;
                    currentStreak += 1 ;
                }
                longestStreak = Math.max(longestStreak , currentStreak);
            }
        }
        return longestStreak ;
    }
}
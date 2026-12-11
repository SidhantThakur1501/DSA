class Solution {
    public int rob(int[] nums) {
        int n = nums.length ;
        if(n==1) return nums[0] ;

        int robLast = robLinear(nums , 0 , n-2);
        int robFirst = robLinear(nums , 1 , n-1);

        return Math.max(robLast , robFirst);
    }
    private int robLinear(int[] nums , int start , int last){
        int prev2 = 0 ;
        int prev1 = 0 ;

        for(int i = start ; i<=last ; i++){
            int current = Math.max(prev1 , prev2+nums[i]);
            prev2 = prev1 ;
            prev1 = current ;
        }
        return prev1 ;
    }
}
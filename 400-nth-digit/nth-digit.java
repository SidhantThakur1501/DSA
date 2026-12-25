class Solution {
    public int findNthDigit(int n) {
        long rem = n ;
        long digits = 1 ;
        long count = 9 ;
        long start = 1 ;

        while(rem > digits * count){
            rem -= digits*count ;
            digits++ ;
            count *= 10 ;
            start *= 10 ;
        }
        long num = start + (rem - 1) / digits ;
        int digitIndex = (int)((rem-1) % digits);
        return Long.toString(num).charAt(digitIndex) - '0';
    }
}
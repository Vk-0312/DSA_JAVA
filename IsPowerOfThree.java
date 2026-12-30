class Solution {
    public boolean isPowerOfThree(int n) {
        long a=3;
        if(n==1)
        {
            return true;
        }
        while(n>a)
        {
            a=a*3;
        }
        return n==a;
    }
}
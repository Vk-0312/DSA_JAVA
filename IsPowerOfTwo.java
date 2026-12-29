class Solution {
    public boolean isPowerOfTwo(int n) {
        long a=2;
        if(n==1)
        {
            return true;
        }
        while(a<n)
        {
            a+=a;
        }
        return a==n;
    }
}
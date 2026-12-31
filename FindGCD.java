class Solution {
    public int findGCD(int[] nums) {
        int s=nums[0];
        int l=nums[0];
        int gcd=1;
        for(int i=0;i<nums.length;i++)
        {
             if(l<nums[i])
            {
                l=nums[i];
            }
            if(s>nums[i])
            {
                s=nums[i];
            }
        }
        for(int i=1;i<=s;i++)
        {
            if((s%i==0) && (l%i==0))
                {
                    gcd=i;
                }
        }
        return gcd;
    }
}
class Solution {
    public int countDigits(int num) {
        int ans=0;
        int a=0;
        int temp=num;
        
        while(temp>0)
        {
            int rem=temp%10;
            a=rem;
            if(num%a==0)
            {
                ans++;
            }
            temp=temp/10;
        }
        return ans;
    }
}
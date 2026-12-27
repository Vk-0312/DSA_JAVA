class Solution {
    public int addDigits(int num) {
        while(num>9)
        {
            int a=0;
            while(num>0)
            {
                int rem=num%10;
                a=a+rem;
                num=num/10;
            }
            num=a;
        }
        return num;
    }
}
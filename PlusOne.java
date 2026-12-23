class Solution {
    public int[] plusOne(int[] digits) {
       for(int i=digits.length-1;i>=0;i--)
       {
        if(digits[i]==9)
        {
            digits[i]=0;
        }
        else
        {
             digits[i]++;
             return digits;
        }
        
           
       }
        digits=new int[digits.length+1];
        digits[0]=1;
        return digits;
    }
}
/* vscode selfwritten correct answer
class plusone
{
    public static void main(String args[])
    {
        int[] digits={9,9,9,9,2,3,1,2,3};
        int[] arr=new int[digits.length+1];
        int ans=0;
        int t=1;
        int size=0;
        int n=1;
        for(int i=digits.length-1;i>=0;i--)
        {
            ans=ans+digits[i]*t;
            t=t*10;
        }
        ans++;
        int t1=ans;
        while(t1>0)
        {
            size++;
            t1=t1/10;
        }
        System.out.print(ans); 
        System.out.println(" "+size);
       size--;
       int size1=size;
        while(size>=0)
        {
            int a=ans%10;
            arr[size]=a;
            size--;
            ans=ans/10;
        }
       
        for(int i=0;i<=size1;i++)
        {
            System.out.print(arr[i]);
        }
    }
}
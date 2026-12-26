class Solution {
    public int singleNumber(int[] nums) {
        int a = 0;
        int[] n = new int[nums.length];
        
        for (int i = 0; i < nums.length; i++) {
            int ans = 0; 
            for (int j = 0; j < nums.length; j++) {
                if (nums[i] == nums[j]) {
                    ans++;
                }
            }
            n[i] = ans; 
        }
        
        for (int i = 0; i < nums.length; i++) {
            if (n[i] == 1) {
                a = nums[i];
                break; 
            }
        }
        
        return a;
    }
}

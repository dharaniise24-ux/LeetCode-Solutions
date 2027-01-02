class Solution {
    public int singleNumber(int[] nums) {
        int ans=0;
        for(int val: nums){
            ans= ans ^ val;//xor (n^n=0 ;n^0=0)
        }
        return ans;
    }
}
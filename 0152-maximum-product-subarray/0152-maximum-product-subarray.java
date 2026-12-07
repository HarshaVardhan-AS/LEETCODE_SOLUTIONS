class Solution {
    public int maxProduct(int[] nums) {
        int n = nums.length;
        if(n == 1)
        return nums[0];
        int pre = 1;
        int suf = 1;
        int ans = nums[0];
        int i;
        for(i = 0; i<n; i++){
            pre*=nums[i];
            suf*=nums[n-i-1];
            ans = Math.max(ans, Math.max(pre,suf));
            if(pre == 0)
            pre =1;
            if(suf == 0)
            suf =1;
        }
        return ans;

    }
}
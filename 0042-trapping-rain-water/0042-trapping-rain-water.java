class Solution {
    public int trap(int[] height) {
        int n = height.length;
        int leftmax = height[0];
        int[] rightmax = new int[n];
        rightmax[n-1] = height[n-1];
        int i;
        int ans = 0;
        for(i= n-2; i>=0; i--){
             rightmax[i] = Math.max(height[i], rightmax[i+1]);
        }
        for(i = 1; i<n; i++){
            leftmax = Math.max(leftmax, height[i]);
            ans+= Math.min(leftmax, rightmax[i]) - height[i];
        }
        return ans;
    }
}
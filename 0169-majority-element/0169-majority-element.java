class Solution {
    public int majorityElement(int[] nums) {
        int n = nums.length;
        int i;
        int count = 1;
        int candidate = nums[0];
        for(i = 1; i<n; i++){
            if(nums[i] == candidate)
            count++;
            else{
                count--;
                if(count == 0){
                candidate = nums[i];
                count++;
                }
            }
        }
        return candidate;
    }
}
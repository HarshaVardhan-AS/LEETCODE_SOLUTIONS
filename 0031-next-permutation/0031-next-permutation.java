class Solution {
    public void nextPermutation(int[] nums) {
        int n = nums.length;
        int pivot = -1;
        int i;
        int temp;
        for(i = n-1; i>0; i--){
            if(nums[i]> nums[i-1]){
            pivot = i-1;
            break;
            }
        }
        if(pivot == -1){
            nums = reverse(nums, 0, n-1);
            return;
        }
        int pos = n-1;
        for(i = n-1; i>=0; i--){
            if(nums[i] > nums[pivot]){
                pos = i;
                break;
            }
        }
        temp = nums[pivot];
        nums[pivot] = nums[pos];
        nums[pos] = temp;
        nums = reverse(nums, pivot+1, n-1);
    }
    public int[] reverse(int[] nums, int left, int right){
        while(left<right){
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;
            left++;
            right--;
        }
        return nums;
    }
}
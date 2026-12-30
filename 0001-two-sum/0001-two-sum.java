class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int n = nums.length;
        int i;
        int[] ans = new int[2];
        for(i = 0; i<n; i++){
            int req = target - nums[i];
            if(map.containsKey(req)){
                ans[0] = map.get(req);
                ans[1] = i;
                break;
            }
            map.put(nums[i], i);
        }
        return ans;
    }
}
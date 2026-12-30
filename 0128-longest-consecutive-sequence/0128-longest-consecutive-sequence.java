class Solution {
    public int longestConsecutive(int[] nums) {
        int n = nums.length;
        int i;
        HashSet<Integer> set = new HashSet<>();
        for(int x : nums)
        set.add(x);
        int max = 0;
        for(int num : set){
            if(!set.contains(num-1)){
                int currentnum = num;
                int cur =1;
                while(set.contains(currentnum+1)){
                    cur++;
                    currentnum+=1;
                }
                max = Math.max(max, cur);
            }
        }
        return max;

    }
}
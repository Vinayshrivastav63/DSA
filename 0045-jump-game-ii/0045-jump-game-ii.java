class Solution {
    public int jump(int[] nums) {
        int j = 0;
        int curr = 0;
        int max = 0;
        int n = nums.length;
        for(int i = 0; i < n-1; i++){
            max = Math.max(max, nums[i] + i);

            if(i == curr){
                j++;
                curr = max;
            }
        }
        return j;

        
    }
}
class Solution {
    public boolean isMiddleElementUnique(int[] nums) {
        int i = 0;
        int j = nums.length-1;
        int k = nums.length/2;
        while(i < j){
            if(nums[k] == nums[i++] || nums[k] == nums[j--]) return false;
        }
        return true;
    }
}
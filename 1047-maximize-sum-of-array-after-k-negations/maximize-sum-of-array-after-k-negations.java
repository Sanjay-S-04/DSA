class Solution {
    public int largestSumAfterKNegations(int[] nums, int k) {
        int n = nums.length;
        int sum = 0;
        Arrays.sort(nums);
        for(int i = 0 ; i < n ; i++){
            if(k>0)
            {
                if(nums[i] < 0)
                {
                    nums[i] = -nums[i];
                    k--;
                }
            }
        }
        Arrays.sort(nums);
        while(k>0)
        {
            nums[0] = -nums[0];
            k--;
        }
        for(int i = 0 ; i < n ; i++)
        {
            sum+=nums[i];
        }
        return sum;
    }
}
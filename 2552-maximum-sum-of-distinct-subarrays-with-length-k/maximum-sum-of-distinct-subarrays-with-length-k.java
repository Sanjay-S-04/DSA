class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        long sum = 0, maxx = 0;
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < k; i++) {
            sum += nums[i];
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }
        if (map.size() == k)
            maxx = sum;
        for (int i = k; i < nums.length; i++)
        {
            sum -= nums[i - k];
            map.put(nums[i - k], map.get(nums[i - k]) - 1);
            if (map.get(nums[i - k]) == 0)
            {
                map.remove(nums[i - k]);
            }
            sum += nums[i];
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
            if (map.size() == k)
            {
                maxx = Math.max(maxx, sum);
            }
        }
        return maxx;
    }
}
class Solution {
    public List<Integer> findMissingElements(int[] nums) {
        List<Integer> res = new ArrayList<>();
        int minn = nums[0];
        int maxx = nums[0];
        Set<Integer> set = new HashSet<>();
        for(int i = 0 ; i < nums.length ; i++)
        {
            minn = Math.min(minn,nums[i]);
            maxx = Math.max(maxx,nums[i]);
            set.add(nums[i]);
        }
        for(int i = minn ; i <= maxx ; i++)
        {
            if(!set.contains(i))
            {
                res.add(i);
            }
        }
        return res;
    }
}
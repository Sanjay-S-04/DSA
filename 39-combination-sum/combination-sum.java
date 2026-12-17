class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        backTrack(0, candidates,target, curr,res);
        return res;
    }
    private void backTrack(int index ,int[] candidates,int target,List<Integer> curr,List<List<Integer>> res){
        if(target == 0)
        {
            res.add(new ArrayList<>(curr));
            return;
        }
        if(target < 0 || index == candidates.length)
        {
            return;
        }

        curr.add(candidates[index]);
        backTrack(index, candidates,target - candidates[index] ,curr,res);
        curr.remove(curr.size()-1);

        backTrack(index+1,candidates,target,curr,res);
    }
}
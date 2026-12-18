class Solution {
    public void r(int i,List<Integer> curr,List<List<Integer>> ans,int [] v,int[] n)
    {          
        if(i==n.length) 
        {
            ans.add(new ArrayList<>(curr));
            return;
        }
        for(int j=0;j<n.length;j++)
        {
            if(v[j]!=1)
            {
            curr.add(n[j]);
            v[j]=1;
            r(i+1,curr,ans,v,n);
            curr.remove(curr.size()-1);
            v[j]=0;
            }
        }
    }
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        int  v[] = new int[nums.length];
        r(0,curr,ans,v,nums);
        return ans;
    }
}
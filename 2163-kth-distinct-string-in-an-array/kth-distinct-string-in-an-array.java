class Solution {
    public String kthDistinct(String[] arr, int k) {
        String [] res = new String[arr.length];
        int l = 0;
        for(int i = 0 ; i < arr.length ; i++)
        {
            boolean isDistinct = true;
            for(int j = 0 ; j < arr.length ; j++)
            {
                if(i != j && arr[i].equals(arr[j]))
                {
                    isDistinct = false;
                    break;
                }
            }
            if(isDistinct){
                res[l] = arr[i];
                l++;
            }
        }
        if(k > l)
        {
            return "";
        }
        else
        {
            return res[k-1];
        }
    }
}
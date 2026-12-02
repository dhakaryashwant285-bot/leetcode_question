class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res=new ArrayList<>();
        f(nums,res,new ArrayList<>(),0);
        return res;
    }
    public void f(int [] nums,List<List<Integer>> res,List<Integer> temp,int idx){
        if(idx==nums.length){
            res.add(new ArrayList<>(temp));
            return;
        }
        temp.add(nums[idx]);
        f(nums,res,temp,idx+1);
        temp.remove(temp.size()-1);
        f(nums,res,temp,idx+1);
    }
}
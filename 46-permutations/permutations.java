class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> res=new ArrayList<>();
        f(nums,res,0);
        return res;
    }
    public void f(int[] nums,List<List<Integer>> res,int idx){
        if(idx==nums.length){
            List<Integer>perms=new ArrayList<>();
            for(int el:nums){
                perms.add(el);
            }
            res.add(perms);
            return ;
        }
        for(int i=idx;i<nums.length;i++){
            swap(nums,i,idx);
            f(nums,res,idx+1);
            swap(nums,i,idx);
        }
    }
    public void swap(int [] nums,int i,int j){
        int temp=nums[i];
        nums[i]=nums[j];
        nums[j]=temp;
    }
}
class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> res =new ArrayList<>();
        boolean[] used=new boolean[nums.length];
        backtrack(nums,used,new ArrayList<>(),res);
        return res;
    }
    static void backtrack(int[] nums,boolean[] used,List<Integer> con,List<List<Integer>> res ){
        if(nums.length==con.size()){
            res.add(new ArrayList<>(con));
            return;
        }

        for(int i=0;i<nums.length;i++){
            if(used[i]){
                continue;
            }
            con.add(nums[i]);
            used[i]=true;

            backtrack(nums,used,con,res);

            con.remove(con.size()-1);
            used[i]=false;
        }
    }
}
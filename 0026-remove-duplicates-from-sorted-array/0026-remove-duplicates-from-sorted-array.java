class Solution {
    public int removeDuplicates(int[] nums) {
    ArrayList<Integer> uni=new ArrayList<>();

    for(int num:nums){
        if(uni.isEmpty() || uni.get(uni.size()-1)!=num){
            uni.add(num);
        }
    }

    for(int i=0;i<uni.size();i++){
        nums[i]=uni.get(i);
    }

    return uni.size();
    }
}
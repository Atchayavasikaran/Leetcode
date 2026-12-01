class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        Map<Integer,Integer> map=new HashMap<>();
        List<Integer> res=new ArrayList<>();

        for(int a:nums){
            map.put(a,map.getOrDefault(a,0)+1);
        }

        for(Map.Entry<Integer,Integer> entry:map.entrySet()){
        if(entry.getValue()>1){
            res.add(entry.getKey());
        }
    }

    return res;
    }
}
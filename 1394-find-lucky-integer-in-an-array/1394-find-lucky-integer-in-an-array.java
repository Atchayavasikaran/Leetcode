class Solution {
    public int findLucky(int[] arr) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int n:arr){
            map.put(n,map.getOrDefault(n,0)+1);
        }
        int maxluck=-1;

        for(Map.Entry<Integer,Integer> entry:map.entrySet()){
            if(entry.getKey().equals(entry.getValue())){
                maxluck=Math.max(maxluck,entry.getKey());
            }
        }
        return maxluck;
        }

    }

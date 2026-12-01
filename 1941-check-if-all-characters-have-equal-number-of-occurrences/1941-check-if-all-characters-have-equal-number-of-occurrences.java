class Solution {
    public boolean areOccurrencesEqual(String s) {
        Map<Character,Integer> coun=new HashMap<>();

        for(char c:s.toCharArray()){
            coun.put(c,coun.getOrDefault(c,0)+1);
        }

        Set<Integer> uni=new HashSet<>(coun.values());

        return uni.size()==1;
        
    }
}
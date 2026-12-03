class Solution {
    public boolean wordPattern(String pattern, String s) {
        String[] word=s.split(" ");
        if(pattern.length()!=word.length){
            return false;
        }

        Map<Character,String> chartostr=new HashMap<>();
        Map<String,Character> strtochar=new HashMap<>();

        for(int i=0;i<pattern.length();i++){
            char c=pattern.charAt(i);
            String wor=word[i];

            if(chartostr.containsKey(c)){
                if(!chartostr.get(c).equals(wor)){
                    return false;
                }
                }
                else{
                    chartostr.put(c,wor);
                
            }
            if(strtochar.containsKey(wor)){
                if(!strtochar.get(wor).equals(c)){
                    return false;
                }
                }else{
                    strtochar.put(wor,c);
                }
            

        }
        return true;
    }
}
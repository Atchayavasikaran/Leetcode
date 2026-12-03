class Solution {
    public int numRescueBoats(int[] people, int limit) {
        Arrays.sort(people);
        int min=0;
        int f=0;
        int nxt=people.length-1;
        while(f<=nxt){
            if(people[f]+people[nxt] <=limit){
                f++;
            }
            nxt--;
            min++;
            
        }
        return min;
    }
}
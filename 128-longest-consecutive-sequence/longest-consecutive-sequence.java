class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        int Longlenght=0;
        for (int num : nums) {
           set.add(num);
        }
       for(int num_1 : set){
        if(!set.contains(num_1-1)){
            int current = num_1;
            int currlength = 1;
            while(set.contains(current+1)){
                currlength +=1;
                current+=1;
            }
            Longlenght = Math.max(Longlenght,currlength);
        }
       }
       return Longlenght; 
    }
}
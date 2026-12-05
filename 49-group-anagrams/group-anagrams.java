class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>> map = new HashMap<String,List<String>>();
        List<List<String>> result = new ArrayList<>();
        for(int i=0;i<strs.length;i++){
            char[] chars = strs[i].toCharArray();
            Arrays.sort(chars);
            String word = new String(chars);
            if(map.containsKey(word)){
                List<String> newWord = map.get(word);
                newWord.add(strs[i]);
            }
            else{
               List<String> newWord = new ArrayList<>();
               newWord.add(strs[i]);
               map.put(word, newWord);
            }
        }
        result.addAll(map.values());
        return result;
        
    }
}
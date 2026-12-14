class Solution {
    public boolean isAnagram(String s, String t) {
        //Use a hashmap to store the alphabet and frequency of it
        HashMap<Character, Integer> map1 = new HashMap<>();
        HashMap<Character, Integer> map2 = new HashMap<>();
        char[] sChar = s.toCharArray();
        char[] tChar = t.toCharArray();

        for(char c: sChar){
            if(!map1.containsKey(c)){
                map1.put(c, 1);
            } else {
                map1.put(c, map1.getOrDefault(c, 0) + 1); //to increment
            }
        }

        for(char c: tChar){
            if(!map2.containsKey(c)){
                map2.put(c, 1);
            } else {
                map2.put(c, map2.getOrDefault(c, 0) + 1);
            }
        }

        if(map1.equals(map2)){
            return true;
        }

        return false;
    }
}

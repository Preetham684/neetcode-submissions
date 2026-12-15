class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> map = new HashMap<>();

        for(String s: strs){
            //Step 1: Convert it into a char array
            //Step 2: Sort it in ascending order of alphabets
            //Step 3: Convert it back to a string 
            //Step 4: Check if the string exists in the hashmap
            //if it does NOT - then add it
            //if it does = then add s to the list of strings needed to be returned

            char[] charArray = s.toCharArray();
            Arrays.sort(charArray);
            String rearranged = String.valueOf(charArray);

            if(!map.containsKey(rearranged)){
                map.put(rearranged, new ArrayList<>());
            }

            map.get(rearranged).add(s);
        }

        return new ArrayList<>(map.values()); //Creates a list of the list of string present in the hashmap because map.values() return a list of all the values present in the map of all keys.
    }
}

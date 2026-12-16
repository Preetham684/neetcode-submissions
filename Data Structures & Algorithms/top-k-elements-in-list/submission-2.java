class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        

    //Store the number and their frequencies
        for(int num: nums){
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        List<Integer> keys = new ArrayList<>(map.keySet()); //map.keySet() returns Set<Integer>
        Collections.sort(keys, (a, b) -> Integer.compare(map.get(b), map.get(a)));

        int[] result = new int[k];
        for(int i = 0; i<k; i++){
            result[i] = keys.get(i);
        } //create a list with the most repeated elements and return that

        return result;
    }
}

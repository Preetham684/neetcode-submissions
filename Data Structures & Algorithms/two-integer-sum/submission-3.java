class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> h = new HashMap<>();
        int indexOfNeeded;
        int needed = 0;
        int[] result = new int[2];

        for(int i =0; i<nums.length; i++){
            needed = target - nums[i];

            //search for needed in the hashmap
            if(h.containsKey(needed)){
                indexOfNeeded = h.get(needed); 
                result[0] = indexOfNeeded;
                result[1] = i;
            } else {
                h.put(nums[i], i); 
            }
        }
        return result;
    }
}

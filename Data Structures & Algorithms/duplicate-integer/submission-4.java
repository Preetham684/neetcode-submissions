class Solution {
    public boolean hasDuplicate(int[] nums) {
        //Use of Hashset/Hashmap would help
        HashSet<Integer> set = new HashSet<>();
        for(int num: nums){
            if(!set.contains(num)){
                set.add(num);
            } else {
                return true;
            }
        }

        return false;
    }
}
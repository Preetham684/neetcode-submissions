class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        int sum = 0;
        
        //Step 1: Sort the array
        Arrays.sort(nums);

        //Step 2: Fix the first element which is 'i'
        for(int i = 0; i<nums.length - 2; i++){
            //First constraint is that no three positive numbers can add up to 0
            if(nums[i] > 0) break;

            //Skip duplicate elements
            if(i>0 && nums[i] == nums[i-1]) continue;

            int left = i + 1;
            int right = nums.length - 1;

            while(left < right){

                sum = nums[i] + nums[left] + nums[right];

                if(sum == 0){
                    result.add(Arrays.asList(nums[i], nums[left], nums[right]));
                    left++;
                    right--;

                //Below two whiles is for duplicates
                    while(left < right && nums[left] == nums[left - 1]) left++;
                    while(left < right && nums[right] == nums[right + 1]) right--;
                } else if (sum < 0){
                    left++;
                } else{
                    right--;
                }
            }
        }

        return result;

        
    }
}

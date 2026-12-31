class Solution {
    public boolean isPalindrome(String s) {
        char[] charArr = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase().toCharArray();
        int left = 0;
        int right = charArr.length - 1;

        for(int i = 0; i<charArr.length - 1; i++){
            if(charArr[left] != charArr[right]){
                return false;
            }

            left++;
            right--;
        }

        return true;
        
    }
}

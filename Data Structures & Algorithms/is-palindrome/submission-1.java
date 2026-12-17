class Solution {
    public boolean isPalindrome(String s) {
        //Step 1: remove the delimiter and consider only ASCII chars
        //Step 2: join the entire sentence together and create 2 pointers
        //Step 3: shift both left and right pointers and compare them

        String withoutDelimiter = s.replace(" ", "");
        int left = 0;
        int right = withoutDelimiter.length() - 1;

        while(left < right){
            //what if left isnt alphanumeric?
            //what if right isnt alphanumeric?
            //otherwise compare the lowercase characters
            //if different - ?
            //if same -> move both pointers one step closer to each other

            if(!Character.isLetterOrDigit(withoutDelimiter.charAt(left))){
                //move left by one step to the right
                left = left + 1;
                continue;
            }

            if(!Character.isLetterOrDigit(withoutDelimiter.charAt(right))){
                //move right by one step to the left
                right = right - 1;
                continue; //continue because the question ignores all non-alphanumeric characters
            }

            if(Character.toLowerCase(withoutDelimiter.charAt(left)) != Character.toLowerCase(withoutDelimiter.charAt(right))){
                return false;
            } else {
                left = left + 1;
                right = right - 1;
            }
        }

        return true;

    }
}

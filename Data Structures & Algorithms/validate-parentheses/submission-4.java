class Solution {
    public boolean isValid(String s) {
        //[{()}]
        if(s.isEmpty()){
            return false;
        }
        
        Stack<Character> st = new Stack<>();

        for(char c: s.toCharArray()){
            if(c == '(' || c == '{' || c == '['){
                st.push(c);
            } else {
                if(st.isEmpty()){
                    return false;
                }
                
                char top = st.peek();

            //check whether opening and closing brackets exist
                if(c == ')' && top != '('){
                    return false;
                }

                if(c == '}' && top != '{'){
                    return false;
                }

                if(c == ']' && top != '['){
                    return false;
                }

                st.pop();
            }
        }

        return st.isEmpty();
    }
}

class Solution {
    public String removeOuterParentheses(String s) {
        int n =s.length();
        StringBuilder result = new StringBuilder();
        int count=0;
        for(int i=0; i<n; i++){
            char ch = s.charAt(i);
            // count=0;
            if(ch=='('){
                if(count>0){
                    result.append(ch);
                }
                count++;
            }
            else{
                count--;
                if(count>0){
                    result.append(ch);
                }
            }
        }
        return result.toString();
    }
}
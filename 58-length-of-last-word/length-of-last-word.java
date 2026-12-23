class Solution {
    public int lengthOfLastWord(String s) {
        int count =0;
        int i;
        for(i=s.length()-1; i>=0; i--){
            char ch = s.charAt(i);
            if(ch == ' ' && count == 0){
                continue;
            }
            if(ch == ' '){
                break;
            }
            count++;
        }
        return count;
    }
}
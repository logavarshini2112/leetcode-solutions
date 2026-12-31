class Solution {
    public String reversePrefix(String word, char ch) {
        int n = word.length();
        int count=0;
        for(int i=0; i<n; i++){
            count++;
            if(word.charAt(i) == ch){
                break;
            }
        }
        if(word.indexOf(ch) == -1){
            return word;
        }
        String rev="";
        for(int i=count-1; i>=0; i--){
            rev=rev+word.charAt(i);
        }
        rev=rev+word.substring(count);
        return rev;

    }
}
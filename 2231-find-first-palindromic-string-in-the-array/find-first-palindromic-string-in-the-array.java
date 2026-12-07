class Solution {
    public String firstPalindrome(String[] words) {
        int n = words.length;
        for(int i=0; i<n; i++){
            StringBuilder one = new StringBuilder(words[i]);
            String rev=one.reverse().toString();
            if(words[i].equals(rev)){
                return words[i];
            }
        }
        return "";

    }
}
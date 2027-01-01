class Solution {
    public String firstPalindrome(String[] words) {
       int n = words.length;
       for(int i=0; i<n; i++){
        String one = words[i];
        String res ="";
        for(int j=one.length()-1; j>=0; j--){
            res=res+one.charAt(j);
        }
        if(one.equals(res)){
            return one;
        }
       }
       return "";
    }
}
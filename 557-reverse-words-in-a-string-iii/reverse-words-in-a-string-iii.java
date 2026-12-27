class Solution {
    public String reverseWords(String s) {
        int n = s.length();
        String[] array = s.split(" ");
        for(int i=0;i<array.length; i++){
            array[i] = new StringBuilder(array[i]).reverse().toString();
        }
        return String.join(" ",array);
    }
}
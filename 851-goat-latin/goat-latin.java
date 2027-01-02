class Solution {
    public String toGoatLatin(String sentence) {
        int n = sentence.length();
      
        String[] word = sentence.split(" ");
           String result ="";
        for(int i=0; i<word.length; i++){
            String words  = word[i];
            char ch = words.charAt(0);
            if(ch == 'a' || ch == 'e'|| ch == 'i' || ch == 'o' || ch == 'u' ||
             ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U')
             {
                words = words + "ma";
            }
            else{
                words=words.substring(1)+ch+"ma";
            } 
             String a="";
            for(int j=0; j<i+1;j++){
              a=a+"a";
            }
         
            result=result + words + a + " ";
        }
        return result.trim();
    }
}
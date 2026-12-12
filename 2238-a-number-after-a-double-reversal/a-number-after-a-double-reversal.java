class Solution {
    public boolean isSameAfterReversals(int num) {
        int alternate = num;
        int digit;
        int first=0;
        while(num>0){
           digit = num%10;
           first=first*10+digit;
           num=num/10;
        }
        int digitone;
        int second=0;
        while(first>0){
            digitone = first%10;
            second = second*10+digitone;
            first=first/10;
        }
        if(second == alternate){
            return true;
        }
        else {
            return false;
        }
    }
}
class Solution {
    public int totalMoney(int n) {
        int total=0;
        int nextweek=1;
        int i;
        for( i =0; i<n; i++){
               total=nextweek+total+(i%7);
               if(i%7 == 6){
                nextweek=nextweek+1;
               }    
           }
               return total;
    }
}
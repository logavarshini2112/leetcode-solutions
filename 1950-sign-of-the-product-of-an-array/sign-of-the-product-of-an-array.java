class Solution {
    public int arraySign(int[] nums) {
        int n = nums.length;
        int product =1;
        int negative=0;
        int positive=0;
        for(int i=0; i<n; i++){
            if(nums[i]==0){
                return 0;
            }
            else if(nums[i]<0){
                negative++;
            }
            else if(nums[i]>0){
                positive++;
            }
        }
        if(negative%2 == 0){
            return 1;
        }
        else{
            return -1;
        }
    }
}
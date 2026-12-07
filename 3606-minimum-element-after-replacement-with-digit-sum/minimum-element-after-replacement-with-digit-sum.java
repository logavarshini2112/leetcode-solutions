class Solution {
    public int minElement(int[] nums) {
        int n = nums.length;
        int temp;
        int sum;
        int digit;
        for(int  i=0; i<n; i++){
            temp = nums[i];
            sum=0;
            while(temp>0){
               digit = temp%10;
               sum=sum+digit;
               temp=temp/10;
            }
            nums[i]=sum;
        }
        int min=nums[0];
        for(int i=0; i<n; i++){
            if(min>nums[i]){
                 min=nums[i];
            }
        }
        return min;
    }
}
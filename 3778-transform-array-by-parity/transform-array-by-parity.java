class Solution {
    public int[] transformArray(int[] nums) {
        int n = nums.length;
        int even=0,odd=0;
        int[] resultarray = new int[n];
        for(int i=0; i<n; i++){
            if(nums[i]%2 == 0){
                  nums[i]=0;
                  even++;
            }
            else{
                nums[i]=1;
                odd++;
            }
        }
        
        for(int i=0; i<even; i++){
            resultarray[i]=0;
        }
        for(int i=even; i<n; i++){
            resultarray[i]=1;
        }
        return resultarray;
    }
}
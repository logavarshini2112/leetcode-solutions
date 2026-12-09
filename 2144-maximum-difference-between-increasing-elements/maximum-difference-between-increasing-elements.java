class Solution {
    public int maximumDifference(int[] nums) {
        int n = nums.length;
        int diff = 0;
        int maxdiff = -1;
        int i,j;
        for(i=0; i<n; i++){
            for( j=i+1; j<n; j++){
                if(nums[i]<nums[j]){
                    diff = nums[j]-nums[i];        
                   if(diff>maxdiff){
                      maxdiff=diff;
        }
        }
            }
        }
        return maxdiff;
    }
}
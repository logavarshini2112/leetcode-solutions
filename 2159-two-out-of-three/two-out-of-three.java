import java.util.*;
class Solution {
    public List<Integer> twoOutOfThree(int[] nums1, int[] nums2, int[] nums3) {
        Set<Integer> one = new HashSet<>();
        Set<Integer> two = new HashSet<>();
        Set<Integer> three = new HashSet<>();
        Set<Integer> result = new HashSet<>();

        //Adding the array  elements to HashSet [] => <>

        for(int i : nums1){
            one.add(i);
        }
        for(int i : nums2){
            two.add(i);
        }
        for(int i : nums3){
            three.add(i);
        }

        //Comparing

        for(int n : one){
            if(two.contains(n) || three.contains(n)){
                result.add(n);
            }
        }

        for(int n : two){
            if( three.contains(n)){
                result.add(n);
            }
        }
        List<Integer> res = new ArrayList<>(result);
        return res;


    }
}
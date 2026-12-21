class Solution {
    public long maximumTripletValue(int[] nums) {

        long result = 0;
        long max1 = 0;
        long maxdiff = 0;

        for(int num : nums){
            result = Math.max(result,maxdiff * num);
            maxdiff = Math.max(maxdiff,max1 - num);
            max1 = Math.max(max1,num);
        }


        return result;
        
    }
}
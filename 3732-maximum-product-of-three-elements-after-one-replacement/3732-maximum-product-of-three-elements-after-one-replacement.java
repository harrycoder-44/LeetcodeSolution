class Solution {
    public long maxProduct(int[] nums) {

        int max = 0;
        int max1 = 0;

        for(int i=0; i<nums.length; i++){
            int n = Math.abs(nums[i]);

            if(n > max){
                max1 = max;   
                max = n;
            }
            else if(n > max1){   
                max1 = n;
            }
        }

        long ans = (long) max * max1 * 100000;  

        return ans;

    }
}
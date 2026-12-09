class Solution {
    public int[] searchRange(int[] nums, int target) {

        int[] arr = new int[2];

        arr[0] = lowerBound(nums,target);

        if (arr[0] == nums.length || nums[arr[0]] != target) {
            return new int[]{-1, -1};
        }

        arr[1] = upperBound(nums,target) - 1;

        return arr;

    }

    private int lowerBound(int[] nums, int target) {
        int low = 0;
        int high = nums.length - 1;
        int ans = nums.length;         
        while (low <= high) {           

            int mid = low + (high - low) / 2;

            if(nums[mid] >= target){
                 ans = mid;

                 high = mid - 1;


            }else{
                low = mid + 1;
            }
        }

        return ans;
    }


    private int upperBound(int[] nums, int target){
        int low = 0;
        int high = nums.length-1;
        int ans = nums.length;          

        while(low <= high){             
            int mid = low + (high - low)/2;

            if(nums[mid] > target){
                ans = mid;

                high = mid - 1;
            }else{
                low = mid + 1;
            }
        }
        return ans;
    }
}
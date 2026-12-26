class Solution {
    public int[] twoSum(int[] nums, int target) {

        Map<Integer, Integer> map = new HashMap<>();

        for(int i=0; i<nums.length; i++){
            map.put(nums[i],i);
        }

        for(int i=0; i<nums.length; i++){
            int a = nums[i];
            int find = target - a;

            if(map.containsKey(find) && map.get(find) != i){
                return new int[] {map.get(find),i};
            }
        }

        return new int[] {-1,-1};
        
    }
}
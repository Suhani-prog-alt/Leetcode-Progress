class Solution {
    public boolean containsDuplicate(int[] nums) {
        Map<Integer, Integer> mp = new HashMap<>();
        for(int i = 0; i<nums.length; i++){
            if(mp.containsKey(nums[i])){
                return true;
            }
            mp.put(nums[i], mp.getOrDefault(nums[i],0)+1);
        }
        return false;
    }
}

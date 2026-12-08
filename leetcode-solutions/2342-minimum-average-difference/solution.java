class Solution {
    public int minimumAverageDifference(int[] nums) {
        // if(nums.length == 0 ) return 0;
        // if(nums.length == 1) return nums[0];
        long [] prefix = new long [nums.length];
        int n = nums.length;
        prefix[0] = nums[0];
        for(int i = 1; i<nums.length; i++){
            prefix[i] = prefix[i-1]+nums[i];
        }
        long [] suffix  = new long [nums.length];
        suffix[nums.length - 1] = 0;
        for(int i = nums.length -2; i>=0; i--){
            suffix[i] = suffix[i+1]+nums[i+1];
        }
        long ans = Long.MAX_VALUE;
        int r = 0;
        for(int i = 0; i<nums.length-1; i++){
            long diff = Math.abs(((prefix[i]/(i+1))-(suffix[i]/(n-i-1))));
            if(diff<ans){
                r = i;
                ans = diff;
            }
        }
        if(prefix[n-1]/n < ans) r = n-1;
        
        return r;
    }
}

class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        // initizlize variables
        int left=0;
        int n=nums.length;
        int sum=0;
        

        int minLength= Integer.MAX_VALUE;
        // move right pointer
        for (int right = 0; right < n; right++) {
            sum+=nums[right];
            while(sum>=target){
                int length=right-left+1;
                minLength=Math.min(minLength,length);
                sum-=nums[left];
                left++;
            }
           
        }
        if(minLength==Integer.MAX_VALUE){
            return 0;
        } else{
            return minLength;
        }
    }
}
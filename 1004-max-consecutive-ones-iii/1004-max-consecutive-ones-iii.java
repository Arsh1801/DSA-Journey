class Solution {
    public int longestOnes(int[] nums, int k) {
        int count = 0;
        int maxcount = 0;
        int i = 0,j=0;
        int zero = 0;
        while( j < nums.length){
            if(nums[j]==1 && zero<=k){
                j++;
                count++;
                maxcount = Math.max(count,maxcount);
            }else if(nums[j] == 0 && zero <k){
                zero++;
                count++;
                j++;
                maxcount = Math.max(count,maxcount);
            }else{
                if(nums[i]==0){
                    i++;
                    j++;
                }else {
                    i++;
                    count--;
                }
            }
        }
        return maxcount;
    }
}
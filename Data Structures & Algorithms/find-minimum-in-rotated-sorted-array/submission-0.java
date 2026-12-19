class Solution {
    public int findMin(int[] nums) {
        int si=0;
        int ei=nums.length-1;
        int ans=Integer.MAX_VALUE;
        while(si<=ei){
            int mid=si+(ei-si)/2;
            if(nums[mid]<=nums[ei]){
                ans=Math.min(ans,nums[mid]);
                ei=mid-1;
            }else{
                si=mid+1;
            }
        }
        return ans;
    }
}

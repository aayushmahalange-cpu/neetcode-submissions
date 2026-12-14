class Solution {
    public int[] productExceptSelf(int[] nums) {
        int dummy[]=new int[nums.length];
        dummy[0]=1;
        int prd=1;
        for(int i=1;i<nums.length;i++){
            prd*=nums[i-1];
            dummy[i]=prd;
        }
        prd=1;
        for(int i=nums.length-2;i>=0;i--){
            prd*=nums[i+1];
            dummy[i]*=prd;
        }
        return dummy;
    }
}  

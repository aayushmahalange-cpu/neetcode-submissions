class Solution {
    public int longestConsecutive(int[] nums) {
      if(nums.length==0)return 0;
      HashSet<Integer>hs=new HashSet<>();
      int ans=Integer.MIN_VALUE;
      for(int x:nums){
        hs.add(x);
      }  
      for(int x:hs){
        if(!hs.contains(x-1)){
            int c=1;
            while(hs.contains(x+1)){
                x++;
                c++;
            }
            ans=Math.max(ans,c);
        }
      }
      return ans;
    }
}

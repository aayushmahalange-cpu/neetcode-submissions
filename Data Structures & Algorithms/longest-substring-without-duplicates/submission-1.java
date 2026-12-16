class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character>hs=new HashSet<>();
        int n=s.length();
        int l=0;
        int ans=0;
        for(int r=0;r<n;r++){
            while(l<n && hs.contains(s.charAt(r))){
                hs.remove(s.charAt(l));
                l++;
            }
            hs.add(s.charAt(r));
            ans=Math.max(r-l+1,ans);
        }
        return ans;
    }
}

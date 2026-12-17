class Solution {
    public String minWindow(String s, String t) {
        int freq[]=new int[128];
        for(int i=0;i<t.length();i++){
            freq[t.charAt(i)]++;
        }
        int l=0;
        int start=0;
        int count=0;
        int maxlen=Integer.MAX_VALUE;
        for(int r=0;r<s.length();r++){
            if(freq[s.charAt(r)]>0){
                count++;
            }
            freq[s.charAt(r)]--;
            while(count==t.length()){
                if(r-l+1<maxlen){
                    maxlen=r-l+1;
                    start=l;
                }
                freq[s.charAt(l)]++;
                if(freq[s.charAt(l)]>0){
                    count--;
                }            
                l++;
            }
        }
        return maxlen==Integer.MAX_VALUE?"":s.substring(start,start+maxlen);
    }
}

class Solution {
    public long check(int []piles,int mid){
        long hr=0;
        for(int x:piles){
            if(x<=mid){
                hr+=1;
            }else{
                hr+=(x+mid-1)/mid;
            }
        }
        return hr;
    }
    public int minEatingSpeed(int[] piles, int h) {
        int l=1;
        int r=Integer.MIN_VALUE;
        for(int x:piles){
            l=Math.min(x,l);
            r=Math.max(x,r);
        }
        while(l<=r){
            int mid=l+(r-l)/2;
            if(check(piles,mid)<=h){
                r=mid-1;
            }else{
                l=mid+1;
            }
        }
        return l;
    }
}

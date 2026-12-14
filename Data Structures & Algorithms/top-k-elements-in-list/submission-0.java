class Solution {
    public class Pair{
        int num;
        int freq;

        public Pair(int num,int freq){
            this.num=num;
            this.freq=freq;
        }
    }
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer>hm=new HashMap<>();
        for(int x:nums){
            hm.put(x,hm.getOrDefault(x,0)+1);
        }
        PriorityQueue<Pair>pq=new PriorityQueue<>((a,b)->Integer.compare(a.freq,b.freq));
        for(Map.Entry<Integer,Integer>entry:hm.entrySet()){
            pq.add(new Pair(entry.getKey(),entry.getValue()));
            if(pq.size()>k){
                pq.poll();
            }
        }
        int ans[]=new int[k];
        for(int i=0;i<k;i++){
            ans[i]=pq.poll().num;
        }
        return ans;
    }
}

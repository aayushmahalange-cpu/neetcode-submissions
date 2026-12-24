class LRUCache {
    int capacity;
    class Node{
        int key;
        int val;
        Node prev;
        Node next;

        Node(int key,int val){
            this.key=key;
            this.val=val;
        }
    }
    HashMap<Integer,Node>hm;
    Node head;
    Node tail;
    public LRUCache(int capacity) {
        this.capacity=capacity;
        hm=new HashMap<>();
        head=new Node(0,0);
        tail=new Node(0,0);
        head.next=tail;
        tail.prev=head;
        
    }
    
    public void remove(Node node){
        node.prev.next=node.next;
        node.next.prev=node.prev;
    }

    public void insert(Node node){
        Node temp=tail.prev;

        temp.next=node;
        node.prev=temp;

        node.next=tail;
        tail.prev=node;

    }
    public int get(int key) {
       if(!hm.containsKey(key))return -1;
       Node node=hm.get(key);
       remove(node);
       insert(node);

       return node.val;

    }
    
    public void put(int key, int value) {
        if(hm.containsKey(key)){
            Node node=hm.get(key);
            node.val=value;
            remove(node);
            insert(node);
        }else{
            if(hm.size()==capacity){
                Node lru=head.next;
                remove(lru);
                hm.remove(lru.key);
            }
            Node node=new Node(key,value);
            insert(node);
            hm.put(key,node);
        }
    }
}

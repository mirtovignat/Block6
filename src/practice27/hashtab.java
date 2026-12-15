package practice27;

public class hashtab {
    private Node[] table;

    private static class Node {
        private String key;
        private String value;
        private Node next;

        public Node(String key,String value){
            this.key=key;
            this.value=value;
        }
    }

    public hashtab(){
        hashtabInit();
    }

    public void hashtabInit(){
        table=new Node[11];
    }

    public int hashtabHash(String key){
        if(key==null){
            return -1;
        }
        return Math.floorMod(key.hashCode(),table.length);
    }

    public boolean hashtabAdd(String key,String value){
        int index=hashtabHash(key);
        if(index==-1 || value==null){
            return false;
        }

        Node current=table[index];
        while(current!=null){
            if(current.key.equals(key)){
                current.value=value;
                return true;
            }
            current=current.next;
        }

        Node node=new Node(key,value);
        node.next=table[index];
        table[index]=node;
        return true;
    }

    public String hashtabLookup(String key){
        int index=hashtabHash(key);
        if(index==-1){
            return null;
        }

        Node current=table[index];
        while(current!=null){
            if(current.key.equals(key)){
                return current.value;
            }
            current=current.next;
        }
        return null;
    }

    public boolean hashtabDelete(String key){
        int index=hashtabHash(key);
        if(index==-1){
            return false;
        }

        Node current=table[index];
        Node previous=null;

        while(current!=null){
            if(current.key.equals(key)){
                if(previous==null){
                    table[index]=current.next;
                }else{
                    previous.next=current.next;
                }
                return true;
            }
            previous=current;
            current=current.next;
        }
        return false;
    }
}
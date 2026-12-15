package practice28;

public class DoubleHashTable {
    private Node[] table;
    private final double min;
    private final double max;

    private static class Node {
        private double key;
        private String value;
        private Node next;

        public Node(double key,String value){
            this.key=key;
            this.value=value;
        }
    }

    public DoubleHashTable(double min,double max){
        if(!Double.isFinite(min) || !Double.isFinite(max) ||
                min>=max || !Double.isFinite(max-min)){
            throw new IllegalArgumentException("некорректный диапазон");
        }
        this.min=min;
        this.max=max;
        hashtabInit();
    }

    public void hashtabInit(){
        table=new Node[11];
    }

    public int hashtabHash(double key){
        if(!Double.isFinite(key) || key<min || key>=max){
            return -1;
        }

        int index=(int)((key-min)/(max-min)*table.length);

        if(index==table.length){
            return table.length-1;
        }
        return index;
    }

    public boolean hashtabAdd(double key,String value){
        int index=hashtabHash(key);
        if(index==-1 || value==null){
            return false;
        }

        Node current=table[index];
        while(current!=null){
            if(current.key==key){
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

    public String hashtabLookup(double key){
        int index=hashtabHash(key);
        if(index==-1){
            return null;
        }

        Node current=table[index];
        while(current!=null){
            if(current.key==key){
                return current.value;
            }
            current=current.next;
        }
        return null;
    }

    public boolean hashtabDelete(double key){
        int index=hashtabHash(key);
        if(index==-1){
            return false;
        }

        Node current=table[index];
        Node previous=null;

        while(current!=null){
            if(current.key==key){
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
package practice28;

import java.util.HashSet;
import java.util.TreeSet;

public class Task1 {
    public static void main(String[] args){
        HashSet<Integer> hashSet=new HashSet<>();

        int[] values={50,10,80,30,20,100,60,40,90,70};

        for(int value:values){
            hashSet.add(value);
        }

        System.out.println("HashSet: "+hashSet);

        TreeSet<Integer> treeSet=new TreeSet<>(hashSet);

        System.out.println("TreeSet: "+treeSet);
    }
}

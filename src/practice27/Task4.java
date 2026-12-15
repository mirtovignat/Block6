package practice27;

import java.util.TreeSet;

public class Task4 {
    public static void main(String[] args){
        TreeSet<Integer> queue=new TreeSet<>();
        int[] values={40,10,70,30,90,20,100,50,80,60};
        for(int value:values){
            queue.add(value);
        }
        System.out.println("приоритетная очередь: "+queue);
        for(int i=0;i<3;i++){
            System.out.println("извлечен элемент: "+queue.pollFirst());
        }
        System.out.println("оставшиеся элементы: "+queue);
    }
}
package practice28;

import java.util.HashMap;
import java.util.Map;

public class Task2 {
    public static HashMap<String,String> createMap(){
        HashMap<String,String> map=new HashMap<>();

        map.put("Иванов","Алексей");
        map.put("Петров","Максим");
        map.put("Сидоров","Алексей");
        map.put("Кузнецов","Иван");
        map.put("Смирнов","Максим");
        map.put("Попов","Алексей");
        map.put("Волков","Дмитрий");
        map.put("Соколов","Сергей");
        map.put("Морозов","Иван");
        map.put("Лебедев","Павел");

        return map;
    }

    public static int getSameFirstNameCount(Map<String,String> map,String name){
        if(map==null || name==null){
            return 0;
        }

        int count=0;
        for(String value:map.values()){
            if(name.equals(value)){
                count++;
            }
        }
        return count;
    }

    public static int getSameLastNameCount(Map<String,String> map,String lastName){
        if(map==null || lastName==null){
            return 0;
        }

        if(map.containsKey(lastName)){
            return 1;
        }
        return 0;
    }
}

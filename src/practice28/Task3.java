package practice28;

public class Task3 {
    private static int total;
    private static int passed;

    private static void check(boolean condition,String name){
        total++;
        if(condition){
            passed++;
            System.out.println("OK: "+name);
        }else{
            System.out.println("FAIL: "+name);
        }
    }

    public static void main(String[] args){
        DoubleHashTable table=new DoubleHashTable(-100,100);

        double[] keys={1.25,1.5,2.75,-25.5,30.8,
                50.5,-80.4,75.3,90.6,-100};

        for(int i=0;i<keys.length;i++){
            check(table.hashtabAdd(keys[i],""+(i+1)),"добавление "+keys[i]);
        }

        for(int i=0;i<keys.length;i++){
            check((""+(i+1)).equals(table.hashtabLookup(keys[i])),"поиск "+keys[i]);
        }

        check(table.hashtabHash(1.25)==table.hashtabHash(1.5) &&
                table.hashtabHash(1.5)==table.hashtabHash(2.75),"коллизия");

        check(table.hashtabAdd(1.25,"новое значение") &&
                        "новое значение".equals(table.hashtabLookup(1.25)),
                "обновление значения");

        System.out.println("1.5: "+table.hashtabLookup(1.5));

        check(table.hashtabDelete(1.5) && table.hashtabLookup(1.5)==null &&
                        "новое значение".equals(table.hashtabLookup(1.25)) &&
                        "3".equals(table.hashtabLookup(2.75)),
                "удаление из середины цепочки");

        System.out.println("1.5 после удаления: "+table.hashtabLookup(1.5));

        check(table.hashtabDelete(2.75) && table.hashtabLookup(2.75)==null &&
                        "новое значение".equals(table.hashtabLookup(1.25)),
                "удаление первого узла");

        check(table.hashtabDelete(1.25) && table.hashtabLookup(1.25)==null,
                "удаление последнего оставшегося узла");

        check(!table.hashtabDelete(1.5),"повторное удаление");
        check(table.hashtabLookup(12.5)==null,"несуществующий ключ");
        check("4".equals(table.hashtabLookup(-25.5)),"остальные данные сохранены");

        check(table.hashtabHash(-100)==0,"нижняя граница");
        check(table.hashtabHash(Math.nextDown(100.0))==10,
                "ключ около верхней границы");

        check(!table.hashtabAdd(100,"1"),"верхняя граница исключена");
        check(!table.hashtabAdd(-101,"1"),"ключ вне диапазона");
        check(!table.hashtabAdd(Double.NaN,"1"),"некорректное число");
        check(!table.hashtabAdd(Double.POSITIVE_INFINITY,"1"),"бесконечность");
        check(!table.hashtabAdd(1.25,null),"null вместо значения");

        check(table.hashtabAdd(-0.0,"ноль") &&
                "ноль".equals(table.hashtabLookup(0.0)),"сравнение нулей");

        table.hashtabInit();

        check(table.hashtabLookup(-25.5)==null,"повторная инициализация");

        check(table.hashtabAdd(1.25,"1") &&
                        "1".equals(table.hashtabLookup(1.25)),
                "добавление после инициализации");

        System.out.println("\nпройдено тестов: "+passed+" из "+total);
        System.out.println("не пройдено: "+(total-passed));
    }
}
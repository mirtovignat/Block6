package practice27;

public class Task1 {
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

    private static void testDictionary(){
        hashtab table=new hashtab();
        String[] keys={"Alex","Ivan","Maria","Anna","Dmitry","Olga","Sergey","Pavel","Elena","Maxim"};

        for(int i=0;i<keys.length;i++){
            check(table.hashtabAdd(keys[i],""+(1001+i)),"добавление "+keys[i]);
        }

        for(int i=0;i<keys.length;i++){
            check((""+(1001+i)).equals(table.hashtabLookup(keys[i])),"поиск "+keys[i]);
        }

        System.out.println("\nПоиск и удаление:");
        String value=table.hashtabLookup("Maria");
        System.out.println("Maria: "+value);
        check("1003".equals(value),"поиск существующего ключа");

        boolean deleted=table.hashtabDelete("Maria");
        System.out.println("удаление Maria: "+deleted);
        check(deleted,"удаление существующего ключа");

        value=table.hashtabLookup("Maria");
        System.out.println("Maria после удаления: "+value);
        check(value==null,"поиск после удаления");
        check(!table.hashtabDelete("Maria"),"повторное удаление");
        check(table.hashtabLookup("Unknown")==null,"несуществующий ключ");
        check("1002".equals(table.hashtabLookup("Ivan")),"остальные данные сохранены");
    }

    private static void testCollisions(){
        System.out.println("\nПроверка коллизий:");
        hashtab table=new hashtab();

        check(table.hashtabHash("Aa")==table.hashtabHash("BB") &&
                table.hashtabHash("BB")==table.hashtabHash("C#"),"совпадение индексов");
        check(table.hashtabAdd("Aa","1"),"добавление Aa");
        check(table.hashtabAdd("BB","2"),"добавление BB");
        check(table.hashtabAdd("C#","3"),"добавление C#");

        check("1".equals(table.hashtabLookup("Aa")),"поиск Aa");
        check("2".equals(table.hashtabLookup("BB")),"поиск BB");
        check("3".equals(table.hashtabLookup("C#")),"поиск C#");

        check(table.hashtabAdd("Aa","10") &&
                "10".equals(table.hashtabLookup("Aa")),"обновление значения");

        check(table.hashtabDelete("BB") && table.hashtabLookup("BB")==null &&
                "10".equals(table.hashtabLookup("Aa")) &&
                "3".equals(table.hashtabLookup("C#")),"удаление из середины цепочки");

        check(table.hashtabDelete("Aa") && table.hashtabLookup("Aa")==null &&
                "3".equals(table.hashtabLookup("C#")),"удаление последнего узла цепочки");

        check(table.hashtabAdd("BB","20"),"повторное добавление BB");
        check(table.hashtabDelete("BB") && table.hashtabLookup("BB")==null &&
                "3".equals(table.hashtabLookup("C#")),"удаление первого узла цепочки");

        check(table.hashtabDelete("C#") && table.hashtabLookup("C#")==null,
                "удаление единственного узла цепочки");
    }

    private static void testErrors(){
        System.out.println("\nДополнительные проверки:");
        hashtab table=new hashtab();

        check(table.hashtabLookup("Alex")==null,"поиск в пустой таблице");
        check(!table.hashtabDelete("Alex"),"удаление из пустой таблицы");
        check(!table.hashtabAdd(null,"1"),"добавление null вместо ключа");
        check(!table.hashtabAdd("Alex",null),"добавление null вместо значения");
        check(table.hashtabHash(null)==-1,"хеширование null");
        check(table.hashtabLookup(null)==null,"поиск null");
        check(!table.hashtabDelete(null),"удаление null");

        check(table.hashtabAdd("zzzzzz","1") && "1".equals(table.hashtabLookup("zzzzzz")),"отрицательный хеш-код");

        table.hashtabInit();
        check(table.hashtabLookup("zzzzzz")==null,"повторная инициализация");
        check(table.hashtabAdd("Alex","1") &&
                "1".equals(table.hashtabLookup("Alex")),"добавление после инициализации");
    }

    public static void main(String[] args){
        testDictionary();
        testCollisions();
        testErrors();
        System.out.println("\nпройдено тестов: "+passed+" из "+total);
        System.out.println("не пройдено: "+(total-passed));
    }
}
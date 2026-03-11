import java.util.HashMap;

public class hashmap {
    public static void main(String[] args){

        HashMap<String,Double> map = new HashMap();
        map.put("apple",0.50);
        map.put("ornage",0.75);
        map.put("banana",0.50);
//        System.out.println(map);
//        map.remove("apple");
//        System.out.println((map.containsKey("pineapple")));
//
//        if(map.containsKey("apple")){
//            System.out.println(map.get("apple"));
//        }
//        else{
//            System.out.println("key not found");
//        }

        for(String key: map.keySet()){
            System.out.println(key +" :$"+map.get(key));
        }

    }
}

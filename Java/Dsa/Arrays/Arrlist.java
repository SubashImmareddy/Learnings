import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

public class Arrlist {
    public static void main(String[] args){
        //we can insert while declaring
        //ArrayList<Integer>numbers = new ArrayList<Integer>(Arrays.asList(10,20,30,40));
        ArrayList<Integer>numbers = new ArrayList<>();
        //insertion after creating
        numbers.add(1);
        numbers.add(2);
        numbers.add(3);
        numbers.add(4);
        System.out.println(numbers);
        ArrayList<String> stringList =new ArrayList<>();
        stringList.add("A");
        stringList.add("B");
        stringList.add("C");
        stringList.add("D");
        stringList.add(4,"E");//index specified
        System.out.println(stringList);
        //accesing elements
        System.out.println(stringList.get(0));

        //transversal1
        for(int i =0;i<stringList.size();i++){
            String letter = stringList.get(i);
            System.out.println(letter);
        }
        //transversal2
        Iterator<String>iterator=stringList.iterator();
        while(iterator.hasNext()){
            String letter = iterator.next();
            System.out.println(letter);
        }
        //searching
        for(String letter:stringList){
            if(letter.equals("E")){
                System.out.println("The element is found");
                break;
            }
        }
        //deleting
        stringList.remove("D");
        stringList.remove(2);



    }
}

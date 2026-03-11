public class Wrapperclasss {
    public static void main(String[] args){

        //autoboxing
        Integer a = 123;
        Double b = 3.14;
        Character c = 'd';
        Boolean d = true;
    //unboxing
        int x =a;
        //same way remaing thngs
        //to string
        String q = Integer.toString(123);
        String w = Double.toString(3.014);
        String e = Character.toString('j');
        String r = Boolean.toString(true);

        //from string to other datatyes

        int m = Integer.parseInt("123");
        double n=Double.parseDouble("3.12");
        char v= "Pizza".charAt(2);
        boolean z=Boolean.parseBoolean("true");

        char letter = 'k';
        System.out.println(Character.isLetter(letter));
        System.out.println(Character.isLowerCase(letter));

    }
}

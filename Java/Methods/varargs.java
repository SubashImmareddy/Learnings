public class varargs {
    public static void main(String[] args){

        System.out.println(average(1,2,3,4));
    }
    static double average(double... numbers){
        if(numbers.length == 0){
            return 0;
        }
        double sum =0;
        for(double number : numbers){
            sum +=number;
        }
        return sum/numbers.length;
    }
}

public class arr2d {
    public static void main(String[] args){

        String [][] grocers={{"apple","mango","orange"},
                            {"potato","tomato","keera"},
                            {"Chicken","Mutton","fish"}};

        for(String[] foods : grocers){
            for(String food : foods){
                System.out.print(food+" ");

            }
            System.out.println();
        }

    }
}

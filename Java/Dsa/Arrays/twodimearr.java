import java.util.Arrays;
class Twodimarr{
    int arr[][]=null;

    //constructor
     Twodimarr(int numberofRows,int numberofColu){
        this.arr=new int[numberofRows][numberofColu];
        for(int row=0;row<arr.length;row++){
            for(int col=0;col<arr[0].length;col++){
                arr[row][col]=Integer.MIN_VALUE;

            }
        }
    }
    //inserting value
    void insertvalue(int row,int col,int valu){
         try{
             if(arr[row][col]==Integer.MIN_VALUE) {
                 ;
                 arr[row][col] = valu;
                 System.out.println("the value is inserted");
             }else{
                 System.out.println("this cell is already occupied");
             }
         }
         catch (ArrayIndexOutOfBoundsException e){
             System.out.println("Invalid index for 2d arr");
         }
    }
    //accessing
    void access(int row,int col){
         System.out.println("\nAccessing Rows: "+row+" col: "+col);
         try{
             System.out.println("Cell value is: "+ arr[row][col]);

         }catch (ArrayIndexOutOfBoundsException e){

             System.out.println("Invalid index for 2d arr");
         }
    }
    //traverse 2d
    void traverse(){
         for(int row=0;row<arr.length;row++){
             for(int col=0;col<arr[0].length;col++){
                 System.out.println(arr[row][col]+" ");
             }
             System.out.println() ;
         }
    }
    //searching
    void search(int value){
        for(int row=0;row<arr.length;row++) {
            for (int col = 0; col < arr[0].length; col++) {
                if (arr[row][col] == value) {
                    System.out.println("Value is found at row: " + row + " col: " + col);
                    return;
                }
            }
        }
System.out.println("Value not found");
    }
    //deleting
    void delete(int row,int col){
           try{
               System.out.println("Successfully deleted: "+arr[row][col]);
               arr[row][col]=Integer.MIN_VALUE;
           }catch(ArrayIndexOutOfBoundsException e){
               System.out.println("this index is not valid for array");
           }
    }
}



public class twodimearr {
    public static void main(String[] args){
        Twodimarr sda=new Twodimarr(2,2);
        sda.insertvalue(0,0,10);
        //System.out.println(Arrays.deepToString(sda.arr));
        sda.insertvalue(0,1,20);
        sda.insertvalue(1,0,30);
        sda.insertvalue(1,1,40);
        sda.access(0,1);
        sda.traverse();
        sda.search(50);
        System.out.println(Arrays.deepToString(sda.arr));
        sda.delete(0,1);
        System.out.println(Arrays.deepToString(sda.arr));

        int[][] int2DArr;
        int2DArr = new int[2][2];
        int2DArr[0][0]=1;
        int2DArr[0][1]=2;
        int2DArr[1][0]=3;
        int2DArr[1][1]=4;
        System.out.println(Arrays.deepToString(int2DArr));

        String s2DArray[][]={{"a","b"},{"c","d"}};
        System.out.println(Arrays.deepToString(s2DArray));


        }
    }


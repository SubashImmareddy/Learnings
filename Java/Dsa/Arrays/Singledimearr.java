class Singledimearr1 {

    int arr[]=null;
    public Singledimearr1(int sizeofArray){
        arr=new int[sizeofArray];
        for(int i=0; i<arr.length;i++){
            arr[i]=Integer.MIN_VALUE;
        }
    }
    public void insert(int location,int valueToBeInserted){

        try{if(arr[location]==Integer.MIN_VALUE){
            arr[location]=valueToBeInserted;
            System.out.println("Sucessful inserted");
        }else {
            System.out.println("This cell is already occupied");
        }
        }catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Invalid index to access array");
        }
    }
    void traversalArray(){
        try{for(int i=0;i< arr.length;i++){
            System.out.print(arr[i]+" ");
        }

        }catch(Exception e ){
            System.out.println("Array no longer exists");
        }


        }
    //search for an element in given ordr
    void searchInArray(int valueToSearch){
        for(int i =0;i< arr.length;i++){
            if(arr[i]==valueToSearch){
                System.out.println(valueToSearch+" is found at the index of "+i);
                return;
            }
        }
        System.out.println(valueToSearch+" element not found");
    }
    //delete value from array
    void delete(int deletenuminde){
        try{
            arr[deletenuminde]=Integer.MIN_VALUE;
            System.out.println("The value has been removed successfully");
        }catch (IndexOutOfBoundsException e){
            System.out.println("The value is not in range ");
        }
    }
}
public class Singledimearr{
    public static void main (String[] args){
        Singledimearr1 sda = new Singledimearr1(10);
        sda.insert(0,0);
        sda.insert(1,10);
        sda.insert(2,11);
        sda.insert(3,12);
        sda.insert(4,13);
        sda.insert(5,14);
        sda.insert(9,15);
//        var firstElement = sda.arr[5];
//        System.out.println(firstElement);

//        System.out.println("Array traversal");
//        sda.traversalArray();
//        sda.searchInArray(99);
        sda.delete(0);
        System.out.println(sda.arr[0]);

    }
}

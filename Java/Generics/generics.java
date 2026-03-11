class Box<T>{
    T item;
    public void setItem(T item){
        this.item=item;
    }
        public T getItem(){
        return this.item;
        }


}
class Product<U,V>{
    U item;
    V price;
        Product(U item,V price){
            this.item=item;
            this.price=price;
        }
        public U getItem(){
            return this.item;
        }
        public V getPrice(){
            return this.price;

        }
}
public class generics {
    public static void main(String[] args){
        Box<String> box = new Box<>();
        box.setItem("Banana");
        System.out.println(box.getItem());

        Product<String,Double> product= new Product<>("Apple",0.50);
        Product<String,Double> product1= new Product<>("Orange",0.70);
        System.out.print(product.getItem()+":");
        System.out.println(product.getPrice());
    }
}

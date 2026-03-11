class User{
    String username;
    String email;
    int age;
    User(String a){
        this.username = a;
        this.email="not provided";
        this.age= 0;
    }
    User(String a,String b){
        this.username=a;
        this.email=b;
    }
    User(String a,String b,int c){
        this.username=a;
        this.email=b;
        this.age=c;
    }
}
public class overloadconstru {
    public static void main(String[] args){
        User user1 = new User("pototo");
        User user2 = new User("mani","Mani@gmail.com");
        User user3 = new User("Subbu","Subbu@gmail.com",10);

        System.out.println(user1.username);
        System.out.println(user2.username);
        System.out.println(user2.email);
    }
}

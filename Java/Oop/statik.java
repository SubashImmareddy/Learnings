class Friend{

    static int numoffrnds;
    String name;

    Friend(String a){
        this.name=a;
        numoffrnds++;
    }

   static void showfrnds(){
        System.out.println("You have "+numoffrnds+" in total");

    }
}

public class statik {
    public static void main(String[] args){
        Friend friend = new Friend("Subash");
        Friend friend1 = new Friend("icecream");
        Friend friend2 = new Friend("ranjith");
        Friend friend3= new Friend("mani");

        System.out.println(friend.name);
        Friend.showfrnds();
    }
}

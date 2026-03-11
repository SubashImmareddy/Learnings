class MyRunnable1 implements Runnable{
    private final String text;
    MyRunnable1(String text){
        this.text=text;
    }
    @Override
    public void run(){
        for(int i =1;i<=5;i++){
            try{
                Thread.sleep(1000);
                System.out.println(text);
            }catch(InterruptedException e){
                throw new RuntimeException(e);
            }
        }
    }
}
public class multithread {
    public static void main(String[] args){
        Thread thread1 =new Thread(new MyRunnable1("PING"));
        Thread thread2 =new Thread(new MyRunnable1("PONG"));
        System.out.println("GAME START!");

        thread1.start();
        thread2.start();

        try{
            thread1.join();
            thread2.join();
        }
        catch(InterruptedException e){
            System.out.println("Main thread was interrupted");
        }

        System.out.println("GAME OVER!");


    }
}

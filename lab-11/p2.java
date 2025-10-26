class gm implements Runnable {
    public void run(){
        for(int i=0;i<10;i++){
            System.out.println("Good Morning");
            try{
                Thread.sleep(1000);
            }
            catch(Exception e){}
        }
    }
}
class gf implements Runnable {
    public void run(){
        for(int i=0;i<10;i++){
            System.out.println("Good Afternoon");
            try{
                Thread.sleep(3000);
            }
            catch(Exception e){}
        }
    }
}

public class p2 {
    public static void main(String[] args) {
        gm g=new gm();
        gf f=new gf();
        Thread t1=new Thread(g);
        Thread t2=new Thread(f);
        t1.start();
        t2.start();
    }
}
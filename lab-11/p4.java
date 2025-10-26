class odd implements Runnable{
    public void run() {
        System.out.println("odd numbers are");
        for(int i=1;i<=20;i++){
            if(i%2==0){
                System.out.print(i+", ");
            }
        }
    }
}

class even implements Runnable{
    public void run() {
        System.out.println("");
        System.out.println("even numbers are");
        for(int i=1;i<=20;i++){
            if(i%2!=0){
                System.out.print(i+", ");
            }
        }
    }
}

public class p4 {
    public static void main(String[] args) {
        odd o=new odd();
        even e=new even();
        Thread t1=new Thread(o);
        Thread t2=new Thread(e);
        t1.start();
        try{
            t1.join();
        }
        catch(Exception ex){
            ex.printStackTrace();
        }
        t2.start();
    }
}

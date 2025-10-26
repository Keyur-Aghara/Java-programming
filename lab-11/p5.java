class ran implements Runnable {
    public void run() {
        double a = Math.random();
        System.out.println("random number is " + a);
    }
}

class squ implements Runnable {
    public void run(double a) {
        if (a % 2 == 0) {
            System.out.println("square of number is " + (a * a));
        }
    }
    public void run(){}
}

class cub implements Runnable {
    public void run(double a) {
        if (a % 2 != 0) {
            System.out.println("cube of number is " + (a * a * a));
        }
    }
    public void run(){}
}

public class p5 {
    public static void main(String[] args) {
        ran r = new ran();
        Thread t = new Thread(r);
        t.start();
    }
}
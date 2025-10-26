interface A {
    int a=1;
    public void Display();
}
interface A1 extends A {
    int a1=2;
    public void Display1();
}
interface A2 extends A {
    int a2=3;
    public void Display2();
}
interface A12 extends A1, A2 {
    int a12=4;
    public void Display12();
}
class B implements A12 {
    public void Display() {
        System.out.println(a);
    }
    public void Display1() {
        System.out.println(a1);
    }
    public void Display2() {
        System.out.println(a2);
    }
    public void Display12() {
        System.out.println(a12);
    }
}
public class p2 {
    public static void main(String[] args) {
        B b=new B();
        b.Display();
        b.Display1();
        b.Display2();
        b.Display12();
    }
}
class Count{
    static int count=0;
    public Count() {
        count++;
    }
    public static void printCount() {
        System.out.println("Number of objects created: " + count);
    }
}
public class p6 {
    public static void main(String[] args) {
        Count obj1 = new Count();
        Count obj2 = new Count();
        Count obj3 = new Count();
        Count obj4 = new Count();
        Count obj5 = new Count();
        Count.printCount();
    }
}
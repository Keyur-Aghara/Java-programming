abstract class Vegetable {
    String color;

    public Vegetable(String color) {
        this.color = color;
    }

    public abstract String toString();
}

class Potato extends Vegetable {
    public Potato(String color) {
        super(color);
    }

    public String toString() {
        return color;
    }
}

class Brinjal extends Vegetable {
    public Brinjal(String color) {
        super(color);
    }

    public String toString() {
        return color;
    }
}

class Tomato extends Vegetable {
    public Tomato(String color) {
        super(color);
    }

    public String toString() {
        return color;
    }
}

public class p1 {
    public static void main(String[] args) {
        Potato p = new Potato("goro");
        Brinjal b = new Brinjal("kalu");
        Tomato t = new Tomato("lal");
        System.out.println(p);
        System.out.println(b);
        System.out.println(t);
    }
}
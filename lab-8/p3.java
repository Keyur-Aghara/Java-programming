interface Transport {
    public void Deliver();
}

abstract class Animal {

    public void Display() {
    }

}

class Tiger extends Animal {
    public void Display() {
        System.out.println("Tiger");
    }
}

class Camel extends Animal implements Transport {
    public void Display() {
        System.out.println("Camel");
    }

    @Override
    public void Deliver() {

    }
}

class Deer extends Animal {
    public void Display() {
        System.out.println("Deer");
    }
}

class Donkey extends Animal implements Transport {
    public void Display() {
        System.out.println("Donkey");
    }

    @Override
    public void Deliver() {

    }
}

public class p3 {
    public static void main(String[] args) {
        Animal[] animals = new Animal[4];
        animals[0] = new Tiger();
        animals[1] = new Camel();
        animals[2] = new Deer();
        animals[3] = new Donkey();
        animals[0].Display();
        animals[1].Display();
        animals[2].Display();
        animals[3].Display();
    }
}
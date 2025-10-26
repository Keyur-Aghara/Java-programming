interface EventListener {

}

interface MouseListener extends EventListener {
    void mouseClicked();

    void mousePressed();

    void mouseReleased();

    void mouseMoved();

    void mouseDragged();
}

interface KeyListener extends EventListener {
    void keyPressed();

    void keyReleased();
}

class Display implements EventListener {
    void mouseClicked() {
        System.out.println("print");
    }

    void mousePressed() {
        System.out.println("pressed");
    }

    void mouseReleased() {
        System.out.println("released");
    }

    void mouseMoved() {
        System.out.println("moved");
    }

    void mouseDragged() {
        System.out.println("dragged");
    }

}

public class p1 {
    public static void main(String[] args) {
        Display listener = new Display();
        listener.mouseClicked();
    }
}
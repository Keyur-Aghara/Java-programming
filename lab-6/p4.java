import java.util.*;

class Sentence {
    String word="";
    int a = 0;
    int e = 0;
    int i = 0;
    int o = 0;
    int u = 0;
    int A = 0;
    int E = 0;
    int I = 0;
    int O = 0;
    int U = 0;

    public void p() {
        System.out.println(word);
        for (int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);
            switch (c) {
                case 'A':
                    A++;
                    break;
                case 'a':
                    a++;
                    break;
                case 'E':
                    E++;
                    break;
                case 'e':
                    e++;
                    break;
                case 'I':
                    I++;
                    break;
                case 'i':
                    i++;
                    break;
                case 'O':
                    O++;
                    break;
                case 'o':
                    o++;
                    break;
                case 'U':
                    U++;
                    break;
                case 'u':
                    u++;
                    break;
            }
        }
        System.out.println("A:"+A);
        System.out.println("a:"+a);
        System.out.println("E:"+E);
        System.out.println("e:"+e);
        System.out.println("I:"+I);
        System.out.println("i:"+i);
        System.out.println("O:"+O);
        System.out.println("o:"+o);
        System.out.println("U:"+U);
        System.out.println("u:"+u);
    }
}

public class p4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String word = "";
        while (!(word.equals("quit"))) {
            System.out.println("enter the sentence");
            word = sc.nextLine();
            Sentence s1 = new Sentence();
            s1.p();
        }
        sc.close();
    }
}
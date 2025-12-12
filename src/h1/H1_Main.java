package h1;

public class H1_Main {
    public static void main(String[] args) {
        Bruch a = new Bruch(25, 5);
        a.shorten();
        System.out.println(a.zaehler + "/" + a.nenner);

        Bruch b = new Bruch(8, 12);
        b.shorten();
        System.out.println(b.zaehler + "/" + b.nenner);

        Bruch c = new Bruch(5, 3);
        Bruch d = new Bruch(15, 9);

        System.out.println(c.hasSameValueAs(d));
    }
}




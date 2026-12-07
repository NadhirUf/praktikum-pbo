package modul_10;

public class LineDemo {
    public static void main(String[] args) {
        Line garisA = new Line(0, 0, 3, 4);
        Line garisB = new Line(0, 0, 6, 8);
        Line garisC = new Line(1, 1, 4, 5);

        System.out.println("Panjang A = " + garisA.getLength());
        System.out.println("Panjang B = " + garisB.getLength());
        System.out.println("Panjang C = " + garisC.getLength());

        System.out.println("A lebih besar dari B? " + garisA.isGreater(garisA, garisB));
        System.out.println("A lebih kecil dari B? " + garisA.isLess(garisA, garisB));
        System.out.println("A sama dengan C? " + garisA.isEqual(garisA, garisC));
    }
}
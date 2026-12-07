package modul_11;

public class Modul_11 {
    public static void main(String[] args) {
        NestedClass.StaticNestedClass statis = new NestedClass.StaticNestedClass();
        statis.panggilPrintNama();

        NestedClass outer = new NestedClass();
        NestedClass.InnerClass inner = outer.new InnerClass();
        inner.tampilJurusan();
    }
}
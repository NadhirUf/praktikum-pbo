public class NonVoidMethod {
    String nama;
    String nim;
 
    public String getNama() {
        return nama;
    }
 
    public String getNIM() {
        return nim;
    }
 
    public static void main(String[] args) {
        NonVoidMethod nv = new NonVoidMethod();
        nv.nama = "Nadhir";
        nv.nim = "L200250027";
 
        System.out.println("Nama : " + nv.getNama());
        System.out.println("NIM  : " + nv.getNIM());
    }
}
package modul_11;

class NestedClass {
    String nama = "Muhammad Nadhir'Ufairoh";
    String nim = "L200250027";

    public void printNama() {
        System.out.println(nama + " : " + nim);
    }

    static class StaticNestedClass {
        static String jurusan = "Teknik Informatika";

        void panggilPrintNama() {                // jawaban no. 1
            NestedClass luar = new NestedClass();
            luar.printNama();
        }
    }

    class InnerClass {
        void tampilJurusan() {                   // jawaban no. 2
            System.out.println("Jurusan : " + StaticNestedClass.jurusan);
        }
    }
}
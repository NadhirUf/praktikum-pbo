package modul_8;

public class CustomerDataDemo {
    public static void main(String[] args) {
        // pakai constructor lengkap (5 parameter)
        CustomerData c1 = new CustomerData("Luffy", "Foosha", "05-05-1995", "Kapten Kapal", 5000000);
        CustomerData c2 = new CustomerData("Zoro", "Shimotsuki", "11-11-1994", "Swordsman", 4500000);
        CustomerData c3 = new CustomerData("Nami", "Cocoyashi", "03-07-1996", "Navigator", 4800000);
        CustomerData c4 = new CustomerData("Usopp", "Syrup Village", "04-02-1996", "Sniper", 3500000);
        CustomerData c5 = new CustomerData("Sanji", "North Blue", "02-03-1993", "Koki", 4200000);
        CustomerData c6 = new CustomerData("Chopper", "Drum Island", "24-12-1999", "Dokter", 3800000);
        CustomerData c7 = new CustomerData("Robin", "Ohara", "06-02-1991", "Arkeolog", 5200000);

        // pakai constructor sebagian data (2 parameter: nama, alamat)
        CustomerData c8 = new CustomerData("Franky", "Water 7");
        CustomerData c9 = new CustomerData("Brook", "West Blue");

        // pakai constructor kosong (default)
        CustomerData c10 = new CustomerData();

        CustomerData[] semuaCustomer = {c1, c2, c3, c4, c5, c6, c7, c8, c9, c10};
        for (CustomerData c : semuaCustomer) {
            c.tampilkanData();
        }
    }
}
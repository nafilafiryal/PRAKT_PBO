package task;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Demonstrasi Method Overriding & Dynamic Method Dispatch ===\n");
        
        Manusia manusia1 = new Dosen();
        Manusia manusia2 = new Mahasiswa();
        
        System.out.println("--- Dosen (melalui referensi Manusia) ---");
        manusia1.bernafas();
        manusia1.makan();
        System.out.println();
        
        System.out.println("--- Mahasiswa (melalui referensi Manusia) ---");
        manusia2.bernafas();
        manusia2.makan();
        System.out.println();
        
        System.out.println("--- Metode Spesifik Dosen ---");
        Dosen dosen = new Dosen();
        dosen.bernafas();
        dosen.makan();
        dosen.lembur();
        System.out.println();
        
        System.out.println("--- Metode Spesifik Mahasiswa ---");
        Mahasiswa mahasiswa = new Mahasiswa();
        mahasiswa.bernafas();
        mahasiswa.makan();
        mahasiswa.tidur();
        System.out.println();
        
        System.out.println("--- Polymorphism dengan Array ---");
        Manusia[] kampus = {new Dosen(), new Mahasiswa(), new Dosen(), new Mahasiswa()};
        
        for (int i = 0; i < kampus.length; i++) {
            System.out.println("Manusia ke-" + (i + 1) + ":");
            kampus[i].bernafas();
            kampus[i].makan();
            System.out.println();
        }
    }
}

package task;

public class Dosen extends Manusia {
    @Override
    public void bernafas() {
        System.out.println("Dosen bernafas dengan teratur saat mengajar");
    }
    
    @Override
    public void makan() {
        System.out.println("Dosen makan di kantin kampus");
    }
    
    public void lembur() {
        System.out.println("Dosen lembur mengoreksi tugas mahasiswa");
    }
}


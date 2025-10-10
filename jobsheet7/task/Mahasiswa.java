package task;

public class Mahasiswa extends Manusia {
    @Override
    public void bernafas() {
        System.out.println("Mahasiswa bernafas dengan tergesa-gesa saat mengejar deadline");
    }
    
    @Override
    public void makan() {
        System.out.println("Mahasiswa makan mie instan di kosan");
    }
    
    public void tidur() {
        System.out.println("Mahasiswa tidur larut malam setelah begadang mengerjakan tugas");
    }
}

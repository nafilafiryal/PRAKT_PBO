public class Segitiga {
    private int sudutAnt;
    
    public Segitiga() {
        this.sudutAnt = 0;
    }
    
    public int totalSudut(int sudutA) {
        return 180 - sudutA;
    }
    
    public int totalSudut(int sudutA, int sudutB) {
        return 180 - (sudutA + sudutB);
    }
    
    public int Keliling(int sisiA, int sisiB, int sisiC) {
        return sisiA + sisiB + sisiC;
    }
    
    public double Keliling(int sisiA, int sisiB) {
        return Math.sqrt(Math.pow(sisiA, 2) + Math.pow(sisiB, 2));
    }
    
    public static void main(String[] args) {
        Segitiga triangle = new Segitiga();
        
        System.out.println("=== Testing Method Overloading ===\n");
        
        int sudut1 = triangle.totalSudut(60);
        System.out.println("totalSudut(60) = " + sudut1 + "°");
        System.out.println("Explanation: 180 - 60 = " + sudut1 + "°\n");
        
        int sudut2 = triangle.totalSudut(60, 50);
        System.out.println("totalSudut(60, 50) = " + sudut2 + "°");
        System.out.println("Explanation: 180 - (60 + 50) = " + sudut2 + "°\n");
        
        int keliling1 = triangle.Keliling(3, 4, 5);
        System.out.println("Keliling(3, 4, 5) = " + keliling1);
        System.out.println("Explanation: 3 + 4 + 5 = " + keliling1 + "\n");
        
        double keliling2 = triangle.Keliling(3, 4);
        System.out.println("Keliling(3, 4) = " + keliling2);
        System.out.println("Explanation: √(3² + 4²) = √(9 + 16) = √25 = " + keliling2);
    }
}

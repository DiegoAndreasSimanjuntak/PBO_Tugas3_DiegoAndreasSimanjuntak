package Latihan_3;

public class MatematikaCanggih extends Matematika {
    private String nim;
    private String nama;

    public MatematikaCanggih(String nim, String nama) {
        this.nim = nim;
        this.nama = nama;
    }

    public void tampilkanInfo() {
        System.out.println("NIM   : " + nim);
        System.out.println("Nama  : " + nama);
    }

    public double perkalian(double a, double b) {
        return a * b;
    }

    public double pembagian(double a, double b) {
        if (b == 0) {
            System.out.println("Error: Pembagian dengan nol!");
            return 0;
        }
        return a / b;
    }

    public double modulus(double a, double b) {
        return a % b;
    }
}


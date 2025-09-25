package main_bangun;

import bangundatar.*;
import bangunruang.*;

public class main {
    public static void main(String[] args) {
        // Bangun Datar
        PersegiPanjang pp = new PersegiPanjang(5, 3);
        PersegiEmpat pe = new PersegiEmpat(4);
        Segitiga s = new Segitiga(6, 4, 5, 4, 3);
        Lingkaran l = new Lingkaran(7);

        System.out.println("=== Bangun Datar ===");
        System.out.println("Persegi Panjang - Keliling: " + pp.keliling() + ", Luas: " + pp.luas());
        System.out.println("Persegi Empat   - Keliling: " + pe.keliling() + ", Luas: " + pe.luas());
        System.out.println("Segitiga        - Keliling: " + s.keliling() + ", Luas: " + s.luas());
        System.out.println("Lingkaran       - Keliling: " + l.keliling() + ", Luas: " + l.luas());

        Balok balok = new Balok(5, 3, 4);
        Prisma prisma = new Prisma(6, 4, 5, 4, 3, 10);
        Tabung tabung = new Tabung(7, 10);
        Kubus kubus = new Kubus(4);

        System.out.println("\n=== Bangun Ruang ===");
        System.out.println("Balok   - Volume: " + balok.volume() + ", Luas Permukaan: " + balok.luasPermukaan());
        System.out.println("Prisma  - Volume: " + prisma.volume() + ", Luas Permukaan: " + prisma.luasPermukaan());
        System.out.println("Tabung  - Volume: " + tabung.volume() + ", Luas Permukaan: " + tabung.luasPermukaan());
        System.out.println("Kubus   - Volume: " + kubus.volume() + ", Luas Permukaan: " + kubus.luasPermukaan());
    }
}

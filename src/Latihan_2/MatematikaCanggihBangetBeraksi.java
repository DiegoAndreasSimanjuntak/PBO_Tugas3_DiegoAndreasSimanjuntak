package Latihan_2;

public class MatematikaCanggihBangetBeraksi {
    public static void main(String[] args) {
        MatematikaCanggihBanget mcb = new MatematikaCanggihBanget();

        int a = 10, b = 5, c = 7;

        System.out.println("a = " + a + ", b = " + b + ", c = " + c);

        System.out.println("Pertambahan (a + b)   : " + mcb.tambah(a, b));
        System.out.println("Perkalian (a * b)     : " + mcb.kali(a, b));

        System.out.println("Modulus (a % b)       : " + mcb.modulus(a, b));

        System.out.println("Pertambahan Tiga (a+b+c) : " + mcb.pertambahanTiga(a, b, c));
    }
}


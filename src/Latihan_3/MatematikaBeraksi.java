package Latihan_3;

public class MatematikaBeraksi {
    public static void main(String[] args) {
        MatematikaCanggih mc = new MatematikaCanggih("24068", "Diego");
        mc.tampilkanInfo();

        System.out.println("\n0Uji Method Pertambahan (Overloading)");
        System.out.println("pertambahan(12.5, 28.7, 14.2) = " + mc.pertambahan(12.5, 28.7, 14.2));
        System.out.println("pertambahan(30.6, 20, 25)     = " + mc.pertambahan(30.6, 20, 25));
        System.out.println("pertambahan(30, 23.6)         = " + mc.pertambahan(30, 23.6));
        System.out.println("pertambahan(6.5, 8)           = " + mc.pertambahan(6.5, 8));

        System.out.println("\nUji Method Pengurangan (Overloading)");
        System.out.println("pengurangan(20.5, 10)         = " + mc.pengurangan(20.5, 10));
        System.out.println("pengurangan(30, 12.7)         = " + mc.pengurangan(30, 12.7));

        System.out.println("\nUji Method Perkalian, Pembagian, Modulus");
        System.out.println("perkalian(12.5, 2)            = " + mc.perkalian(12.5, 2));
        System.out.println("pembagian(28.7, 7)            = " + mc.pembagian(28.7, 7));
        System.out.println("modulus(14.2, 5)              = " + mc.modulus(14.2, 5));
    }
}


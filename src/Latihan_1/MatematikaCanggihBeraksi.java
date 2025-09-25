package Latihan_1;

public class MatematikaCanggihBeraksi {
    public static void main(String[] args) {
        MatematikaCanggih mc = new MatematikaCanggih();

        int a = 20, b = 6;

        System.out.println("a = " + a + ", b = " + b);
        System.out.println("Tambah  : " + mc.tambah(a, b));
        System.out.println("Kurang  : " + mc.kurang(a, b));
        System.out.println("Kali    : " + mc.kali(a, b));
        System.out.println("Bagi    : " + mc.bagi(a, b));
        System.out.println("Modulus : " + mc.modulus(a, b));
    }
}

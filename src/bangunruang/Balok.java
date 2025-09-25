package bangunruang;

import bangundatar.PersegiPanjang;

public class Balok extends PersegiPanjang {
    private double tinggi;

    public Balok(double panjang, double lebar, double tinggi) {
        super(panjang, lebar);
        this.tinggi = tinggi;
    }

    public double volume() {
        return super.luas() * tinggi;
    }

    public double luasPermukaan() {
        return 2 * (super.luas() + (super.keliling() / 2) * tinggi);
    }
}

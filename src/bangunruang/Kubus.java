package bangunruang;

import bangundatar.PersegiEmpat;

public class Kubus extends PersegiEmpat {
    public Kubus(double sisi) {
        super(sisi);
    }

    public double volume() {
        return Math.pow(super.luas(), 1.5); // sisi^3
    }

    public double luasPermukaan() {
        return 6 * super.luas();
    }
}

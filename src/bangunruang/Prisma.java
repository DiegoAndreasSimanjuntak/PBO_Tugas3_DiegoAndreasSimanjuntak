package bangunruang;

import bangundatar.Segitiga;

public class Prisma extends Segitiga {
    private double tinggiPrisma;

    public Prisma(double alas, double tinggiSegitiga, double sisiA, double sisiB, double sisiC, double tinggiPrisma) {
        super(alas, tinggiSegitiga, sisiA, sisiB, sisiC);
        this.tinggiPrisma = tinggiPrisma;
    }

    public double volume() {
        return super.luas() * tinggiPrisma;
    }

    public double luasPermukaan() {
        return 2 * super.luas() + super.keliling() * tinggiPrisma;
    }
}

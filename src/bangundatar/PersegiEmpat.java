package bangundatar;

public class PersegiEmpat extends BangunDatar {
    private double sisi;

    public PersegiEmpat(double sisi) {
        this.sisi = sisi;
    }

    @Override
    public double keliling() {
        return 4 * sisi;
    }

    @Override
    public double luas() {
        return sisi * sisi;
    }
}

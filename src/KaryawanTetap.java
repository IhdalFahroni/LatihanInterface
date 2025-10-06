public class KaryawanTetap extends Karyawan{
    private double gajiPokok;
    private double bonus;

    public KaryawanTetap(String nama, double gajiPokok, double bonus) {
        super(nama);
        this.gajiPokok = gajiPokok;
        this.bonus = bonus;
    }

    @Override
    public double hitungGaji() {
        return gajiPokok + bonus;
    }
}
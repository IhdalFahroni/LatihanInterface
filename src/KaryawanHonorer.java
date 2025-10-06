public class KaryawanHonorer extends Karyawan{
    private double upahPerJam;
    private int totalJamKerja;

    public KaryawanHonorer(String nama, double upahPerJam, int totalJamKerja) {
        super(nama);
        this.upahPerJam = upahPerJam;
        this.totalJamKerja = totalJamKerja;
    }

    @Override
    public double hitungGaji() {
        return upahPerJam * totalJamKerja;
    }
}
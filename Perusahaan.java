public class Perusahaan {
    public static void main(String[] args) {
        Payable[] daftarGaji = new Payable[2];
        daftarGaji[0] = new KaryawanTetap("Ihdal", 5000000, 1000000);
        daftarGaji[1] = new KaryawanHonorer("Enji", 50000, 80);
        for (Payable p : daftarGaji) {
            System.out.println("Gaji untuk " + ((Karyawan)p).getNama() + " adalah: Rp " + p.hitungGaji());
        }
    }
}
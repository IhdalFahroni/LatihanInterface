public abstract class Karyawan implements Payable{
    protected String nama;

    public Karyawan(String nama) {
        this.nama = nama;
    }

    public String getNama() {
        return nama;
    }
    
}

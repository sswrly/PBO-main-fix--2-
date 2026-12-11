package Pertemuan6;

public class Hewan {
    private String nama;
    private String jenis;
    private Pemilik pemilik; // hewan "punya" pemilik

    public Hewan(String nama, String jenis, Pemilik pemilik) {
        this.nama = nama;
        this.jenis = jenis;
        this.pemilik = pemilik;
    }

    public String getNama() { return nama; }
    public String getJenis() { return jenis; }
    public Pemilik getPemilik() { return pemilik; }
}

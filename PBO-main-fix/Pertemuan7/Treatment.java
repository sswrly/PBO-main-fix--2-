package Pertemuan7;

public class Treatment {
    private String namaTreatment;
    private int harga;

    public Treatment(String namaTreatment, int harga) {
        this.namaTreatment = namaTreatment;
        setHarga(harga);
    }

    public String getNamaTreatment() { return namaTreatment; }
    public int getHarga() { return harga; }

    public void setHarga(int harga) {
        if (harga > 0) {
            this.harga = harga;
        } else {
            System.out.println("Harga harus lebih dari 0!");
        }
    }
}

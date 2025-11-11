package model;

public class CuacaData {
  private String kota;
    private double suhu;
    private String deskripsi;
    private int kelembaban;
    private double tekanan;
    private double kecepatanAngin;
    private double jarakPandang;
    private String waktu;

    public CuacaData(String kota, double suhu, String deskripsi, int kelembaban,
                     double tekanan, double kecepatanAngin, double jarakPandang, String waktu) {
        this.kota = kota;
        this.suhu = suhu;
        this.deskripsi = deskripsi;
        this.kelembaban = kelembaban;
        this.tekanan = tekanan;
        this.kecepatanAngin = kecepatanAngin;
        this.jarakPandang = jarakPandang;
        this.waktu = waktu;
    }

    // Getter agar bisa dipakai di tabel atau tampilkan di label
    public String getKota() { return kota; }
    public double getSuhu() { return suhu; }
    public String getDeskripsi() { return deskripsi; }
    public int getKelembaban() { return kelembaban; }
    public double getTekanan() { return tekanan; }
    public double getKecepatanAngin() { return kecepatanAngin; }
    public double getJarakPandang() { return jarakPandang; }
    public String getWaktu() { return waktu; }
}

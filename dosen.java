class Dosen {
    // atribut (encapsulation)
    private String nama;
    private String nidn;
    private String bidang;

    // setter
    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setNidn(String nidn) {
        this.nidn = nidn;
    }

    public void setBidang(String bidang) {
        this.bidang = bidang;
    }

    // getter
    public String getNama() {
        return nama;
    }

    public String getNidn() {
        return nidn;
    }

    public String getBidang() {
        return bidang;
    }

    // method tambahan
    public void tampilkanData() {
        System.out.println("Nama Dosen : " + nama);
        System.out.println("NIDN       : " + nidn);
        System.out.println("Bidang     : " + bidang);
    }
}
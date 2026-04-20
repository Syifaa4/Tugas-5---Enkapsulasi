class MataKuliah {
    // atribut (encapsulation)
    private String kodeMK;
    private String namaMK;
    private int sks;

    // setter
    public void setKodeMK(String kodeMK) {
        this.kodeMK = kodeMK;
    }

    public void setNamaMK(String namaMK) {
        this.namaMK = namaMK;
    }

    public void setSks(int sks) {
        this.sks = sks;
    }

    // getter
    public String getKodeMK() {
        return kodeMK;
    }

    public String getNamaMK() {
        return namaMK;
    }

    public int getSks() {
        return sks;
    }

    // method tambahan
    public void tampilkanData() {
        System.out.println("Kode MK   : " + kodeMK);
        System.out.println("Nama MK   : " + namaMK);
        System.out.println("SKS       : " + sks);
    }
}
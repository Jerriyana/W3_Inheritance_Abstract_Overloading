package w3_inheritance_abstract_overloading;

public class MataKuliah {
    private String kode; 
    private String nama; 
    private Boolean status;

    public MataKuliah(String kode, String nama, Boolean status) {
        this.kode = kode;
        this.nama = nama;
        this.status = status;
    }

    public String getKode() {
        return kode;
    }

    public String getNama() {
        return nama;
    }

    public Boolean getStatus() {
        return status;
    }

    public void setKode(String kode) {
        this.kode = kode;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setStatus(Boolean status) {
        this.status = status;
    }        
}

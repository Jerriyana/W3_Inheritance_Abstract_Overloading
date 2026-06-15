package w3_inheritance_abstract_overloading;

import java.util.ArrayList;
import java.util.List;

public class Mahasiswa extends User {
    private String nim;
    private String nama;    
    private int tahunMasuk;
    private int tahunKeluar;

    public Mahasiswa(String email, String password, boolean status, UserType usertype, String nim, String nama, int tahunMasuk, int tahunKeluar) {
        super(email, password, status, usertype);
        this.nim = nim;
        this.nama = nama;        
        this.tahunMasuk = tahunMasuk;
        this.tahunKeluar = tahunKeluar;
    }

    public String getNim() {
        return nim;
    }

    public String getNama() {
        return nama;
    }

    public void setNim(String nim) {
        this.nim = nim;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public int getTahunMasuk() {
        return tahunMasuk;
    }

    public int getTahunKeluar() {
        return tahunKeluar;
    }

    public double hitungIP() {
        double ip = 0;
        double totalMatkul = 0;
        for (int i = 0; i < Main.listKrs.size(); i++) {
            if (Main.listKrs.get(i).getMahasiswa().getNim().equals(this.nim)) {
                ip += Main.listKrs.get(i).getNilai();      
                totalMatkul++;
            }
        }        
        if (totalMatkul ==0){
            return 0;
        } else{
            ip = ip / totalMatkul;        
        }
        return ip;
    }
}

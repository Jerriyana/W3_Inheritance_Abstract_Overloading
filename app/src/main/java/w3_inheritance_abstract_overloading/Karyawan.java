package w3_inheritance_abstract_overloading;

public abstract class Karyawan extends User{
    private String nik;

    public Karyawan(String email, String password, boolean status, UserType usertype, String nik) {
        super(email, password, status, usertype);
        this.nik = nik;
    }

    public String getNik() {
        return nik;
    }

    public abstract double hitungGaji();        
}

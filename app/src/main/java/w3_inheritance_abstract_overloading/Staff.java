package w3_inheritance_abstract_overloading;

public class Staff extends Karyawan{
    private double gajiPokok;

    public Staff(String email, String password, boolean status, UserType usertype, String nik, double gajiPokok) {
        super(email, password, status, usertype, nik);
        this.gajiPokok = gajiPokok;
    }

    public double getGajiPokok() {
        return gajiPokok;
    }

    @Override
    public double hitungGaji(){
        return getGajiPokok();
    }
}

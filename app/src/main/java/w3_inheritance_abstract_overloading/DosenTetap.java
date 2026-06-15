package w3_inheritance_abstract_overloading;

public class DosenTetap extends Karyawan{
    private double gajiPokok;
    private double honorPerSks;
    private int totalSks;
    
    public DosenTetap(String email, String password, boolean status, UserType usertype, String nik, double gajiPokok,
            double honorPerSks, int totalSks) {
        super(email, password, status, usertype, nik);
        this.gajiPokok = gajiPokok;
        this.honorPerSks = honorPerSks;
        this.totalSks = totalSks;
    }

    public double getGajiPokok() {
        return gajiPokok;
    }
    public double getHonorPerSks() {
        return honorPerSks;
    }
    public int getTotalSks() {
        return totalSks;
    }

    @Override
    public double hitungGaji(){
       return getGajiPokok() + (getHonorPerSks() * getTotalSks());
    }

}

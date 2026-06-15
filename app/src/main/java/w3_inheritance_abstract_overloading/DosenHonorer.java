package w3_inheritance_abstract_overloading;

public class DosenHonorer extends Karyawan{
    private double honorPerSks;
    private int totalSks;
    
    public DosenHonorer(String email, String password, boolean status, UserType usertype, String nik,
            double honorPerSks, int totalSks) {
        super(email, password, status, usertype, nik);
        this.honorPerSks = honorPerSks;
        this.totalSks = totalSks;
    }

    public double getHonorPerSks() {
        return honorPerSks;
    }

    public int getTotalSks() {
        return totalSks;
    }    

    @Override 
    public double hitungGaji(){
        return (getHonorPerSks() * getTotalSks());
    }
    
}

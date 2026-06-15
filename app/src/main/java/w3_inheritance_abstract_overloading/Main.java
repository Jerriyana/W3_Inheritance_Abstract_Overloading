package w3_inheritance_abstract_overloading;

import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public class Main {
    public static List<Mahasiswa> listMahasiswa = new ArrayList<>();
    public static List<MataKuliah> listMataKuliah = new ArrayList<>();
    public static List<Karyawan> listKaryawan = new ArrayList<>();
    public static List<KRS> listKrs = new ArrayList<>();

    public static void main(String[] args) {
        initDummyData();
        Scanner scan = new Scanner(System.in);
        int pilihMenu = -1;
        while (pilihMenu != 0) {
            System.out.println("Menu");
            System.out.println("1. Mata Kuliah");
            System.out.println("2. Mahasiswa");
            System.out.println("3. Kartu Rencana Studi");
            System.out.println("4. List Mahasiswa by Matakuliah");
            System.out.println("5. List Matakuliah by Mahasiswa");
            System.out.println("6. Karyawan");
            System.out.println("Pilih: ");
            pilihMenu = scan.nextInt();
            switch (pilihMenu) {
                case 1: {
                    System.out.println("1. Tambah");
                    System.out.println("2. Edit");
                    int pilihSubMenu = scan.nextInt();
                    switch (pilihSubMenu) {
                        case 1: {
                            scan.nextLine();
                            System.out.print("Kode Matkul : ");
                            String kodeMatkul = scan.nextLine();
                            System.out.print("Nama Matkul : ");
                            String namaMatkul = scan.nextLine();
                            System.out.print("Status Aktif (true/false): ");
                            Boolean status = scan.nextBoolean();
                            listMataKuliah.add(new MataKuliah(kodeMatkul, namaMatkul, status));
                            break;
                        }
                        case 2: {
                            scan.nextLine();
                            for (int i = 0; i < listMataKuliah.size(); i++) {
                                System.out.print(i + 1 + ". ");
                                System.out.print(listMataKuliah.get(i).getKode() + ", ");
                                System.out.print(listMataKuliah.get(i).getNama() + ", ");
                                System.out.println(listMataKuliah.get(i).getStatus());
                            }
                            System.out.print("pilih mata kuliah : ");
                            int pilihMatkul = scan.nextInt();
                            int indeksMataKuliah = pilihMatkul - 1;
                            if (indeksMataKuliah >= 0 && indeksMataKuliah < listMataKuliah.size()) {
                                scan.nextLine();
                                System.out.print("Kode Matkul : ");
                                String kodeMatkul = scan.nextLine();
                                System.out.print("Nama Matkul : ");
                                String namaMatkul = scan.nextLine();
                                System.out.print("Status Aktif (true/false): ");
                                Boolean status = scan.nextBoolean();
                                listMataKuliah.get(indeksMataKuliah).setKode(kodeMatkul);
                                listMataKuliah.get(indeksMataKuliah).setNama(namaMatkul);
                                listMataKuliah.get(indeksMataKuliah).setStatus(status);
                                System.out.println("Mata Kuliah berhasil diperbaharui");
                                System.out.println("======================");
                                System.out.println("Hasil Edit Mata Kuliah ");
                                System.out.println("Kode : " + listMataKuliah.get(indeksMataKuliah).getKode());
                                System.out.println("Nama : " + listMataKuliah.get(indeksMataKuliah).getNama());
                                System.out.println("Status : " + listMataKuliah.get(indeksMataKuliah).getStatus());
                            } else {
                                System.out.println("Mata Kuliah yang dipilih tidak ada");
                            }
                            break;
                        }
                    }
                    break;
                }
                case 2: {
                    System.out.println("1. Tambah");
                    System.out.println("2. Edit");
                    System.out.println("3. Hitung IP");
                    int pilihSubMenu = scan.nextInt();
                    switch (pilihSubMenu) {
                        case 1: {
                            System.out.print("Email: ");
                            String email = scan.nextLine();
                            System.out.print("Password: ");
                            String password = scan.nextLine();
                            System.out.print("Status Aktif (true/false): ");
                            Boolean status = scan.nextBoolean();
                            scan.nextLine();

                            System.out.print("Nim: ");
                            String nim = scan.nextLine();
                            System.out.print("Nama Mahasiswa: ");
                            String namaMahasiswa = scan.nextLine();
                            System.out.print("Tahun Masuk: ");
                            int tahunMasuk = scan.nextInt();
                            System.out.print("Tahun Keluar: ");
                            int tahunKeluar = scan.nextInt();
                            scan.nextLine();

                            listMahasiswa.add(new Mahasiswa(email, password, status, UserType.MAHASISWA, nim,
                                    namaMahasiswa, tahunMasuk, tahunKeluar));
                            break;
                        }
                        case 2: {
                            scan.nextLine();
                            for (int i = 0; i < listMahasiswa.size(); i++) {
                                System.out.print(i + 1 + ". ");
                                System.out.print("email: " + listMahasiswa.get(i).getEmail() + ", ");
                                System.out.print("password: " + listMahasiswa.get(i).getPassword() + ", ");
                                System.out.print("status: " + listMahasiswa.get(i).isStatus() + ", ");
                                System.out.print("nim: " + listMahasiswa.get(i).getNim() + ", ");
                                System.out.print("nama: " + listMahasiswa.get(i).getNama() + ", ");
                                System.out.print("tahun masuk: " + listMahasiswa.get(i).getTahunMasuk() + ", ");
                                System.out.println("tahun keluar: " + listMahasiswa.get(i).getTahunKeluar());
                            }
                            System.out.print("pilih mahasiswa : ");
                            int pilihMahasiswa = scan.nextInt();
                            int indeksMahasiswa = pilihMahasiswa - 1;
                            if (indeksMahasiswa >= 0 && indeksMahasiswa < listMahasiswa.size()) {
                                scan.nextLine();

                                System.out.print("Email: ");
                                String email = scan.nextLine();
                                System.out.print("Password: ");
                                String password = scan.nextLine();
                                System.out.print("Status Aktif (true/false): ");
                                Boolean status = scan.nextBoolean();
                                scan.nextLine();

                                System.out.print("Nim: ");
                                String nim = scan.nextLine();
                                System.out.print("Nama Mahasiswa: ");
                                String namaMahasiswa = scan.nextLine();
                                System.out.print("Tahun Masuk: ");
                                int tahunMasuk = scan.nextInt();
                                System.out.print("Tahun Keluar: ");
                                int tahunKeluar = scan.nextInt();
                                scan.nextLine();

                                listMahasiswa.set(indeksMahasiswa, new Mahasiswa(email, password, status,
                                        UserType.MAHASISWA, nim, namaMahasiswa, tahunMasuk, tahunKeluar));

                                System.out.println("Mahasiswa berhasil diperbaharui");
                                System.out.println("======================");
                                System.out.println("Hasil Edit Mahasiswa ");
                                System.out.println("Email: " + listMahasiswa.get(indeksMahasiswa).getEmail());
                                System.out.println("Password: " + listMahasiswa.get(indeksMahasiswa).getPassword());
                                System.out.println("Status : " + listMahasiswa.get(indeksMahasiswa).isStatus());
                                System.out.println("Nim : " + listMahasiswa.get(indeksMahasiswa).getNim());
                                System.out.println("Nama : " + listMahasiswa.get(indeksMahasiswa).getNama());
                                System.out
                                        .println("Tahun Masuk : " + listMahasiswa.get(indeksMahasiswa).getTahunMasuk());
                                System.out.println(
                                        "Tahun Keluar : " + listMahasiswa.get(indeksMahasiswa).getTahunKeluar());
                            } else {
                                System.out.println("Mahasiswa yang dipilih tidak ada");
                            }
                            break;
                        }
                        case 3: {
                            scan.nextLine();
                            System.out.print("Masukkan NIM Mahasiswa: ");
                            String cariNim = scan.nextLine();
                            boolean ketemu = false;
                            for (Mahasiswa m : listMahasiswa) {
                                if (m.getNim().equals(cariNim)) {
                                    System.out.println("IP " + m.getNama() + " : " + m.hitungIP());
                                    ketemu = true;
                                    break;
                                }
                            }
                            if (ketemu == false) {
                                System.out.println("Mahasiswa tidak ditemukan.");
                            }
                            break;
                        }
                    }
                    break;
                }
                case 3: {
                    System.out.println("1. Tambah");
                    System.out.println("2. Edit");
                    int pilih = scan.nextInt();
                    switch (pilih) {
                        case 1: {
                            System.out.println("Daftar Mahasiswa");
                            for (int i = 0; i < listMahasiswa.size(); i++) {
                                System.out.print(i + 1 + ". ");
                                System.out.print("email: " + listMahasiswa.get(i).getEmail() + ", ");
                                System.out.print("password: " + listMahasiswa.get(i).getPassword() + ", ");
                                System.out.print("status: " + listMahasiswa.get(i).isStatus() + ", ");
                                System.out.print("nim: " + listMahasiswa.get(i).getNim() + ", ");
                                System.out.print("nama: " + listMahasiswa.get(i).getNama() + ", ");
                                System.out.print("tahun masuk: " + listMahasiswa.get(i).getTahunMasuk() + ", ");
                                System.out.println("tahun keluar: " + listMahasiswa.get(i).getTahunKeluar());
                            }
                            System.out.print("pilih mahasiswa : ");
                            int pilihMahasiswa = scan.nextInt();
                            int indeksMahasiswa = pilihMahasiswa - 1;

                            if (indeksMahasiswa < 0 || indeksMahasiswa >= listMahasiswa.size()) {
                                System.out.println("Indeks tidak valid");
                                break;
                            }

                            Mahasiswa mahasiswaDipilih = listMahasiswa.get(indeksMahasiswa);
                            if (mahasiswaDipilih.isStatus() == false) {
                                System.out.println("Mahasiswa tidak aktif");
                                break;
                            }

                            System.out.println("Daftar Matakuliah");
                            for (int i = 0; i < listMataKuliah.size(); i++) {
                                System.out.print(i + 1 + ". ");
                                System.out.print(listMataKuliah.get(i).getKode() + ", ");
                                System.out.print(listMataKuliah.get(i).getNama() + ", ");
                                System.out.println(listMataKuliah.get(i).getStatus());
                            }
                            System.out.print("pilih mata kuliah : ");
                            int pilihMatkul = scan.nextInt();
                            int indeksMataKuliah = pilihMatkul - 1;
                            MataKuliah mataKuliahDipilih = listMataKuliah.get(indeksMataKuliah);
                            if (mataKuliahDipilih.getStatus() == false) {
                                System.out.println("Matakuliah tidak aktif");
                                break;
                            }

                            boolean sudahAmbil = false;
                            for (int i = 0; i < listKrs.size(); i++) {
                                if (listKrs.get(i).getMahasiswa().getNim().equals(mahasiswaDipilih.getNim()) &&
                                        listKrs.get(i).getMatakuliah().getKode().equals(mataKuliahDipilih.getKode())) {
                                    sudahAmbil = true;
                                    break;
                                }
                            }

                            if (sudahAmbil == true) {
                                System.out.println("Mata kuliah sudah diambil");
                                break;
                            }

                            System.out.print("Input Nilai : ");
                            float nilai = scan.nextFloat();

                            listKrs.add(new KRS(mahasiswaDipilih, mataKuliahDipilih, nilai));
                            break;
                        }
                        case 2: {
                            System.out.println("1. Drop matakuliah");
                            System.out.println("2. Ubah nilai");
                            System.out.print("Pilih Sub Menu: ");
                            int pilihSubMenu = scan.nextInt();
                            scan.nextLine(); // Clear buffer setelah nextInt

                            // Jika list KRS ternyata masih kosong gres
                            if (listKrs.isEmpty()) {
                                System.out.println("Belum ada data KRS yang diambil.");
                                break;
                            }

                            System.out.println("Daftar Mahasiswa dan Mata Kuliah");
                            for (int i = 0; i < listKrs.size(); i++) {
                                System.out.print((i + 1) + ". ");
                                listKrs.get(i).printFormatNama(); // <--- MANFAATKAN FUNGSI UTILITY BIAR CLEAN!
                            }

                            switch (pilihSubMenu) {
                                case 1: {
                                    System.out.print("Mahasiswa - Matkul yang mau di drop :  ");
                                    int pilihKrs = scan.nextInt();
                                    scan.nextLine(); // Clear buffer

                                    int indeksKrs = pilihKrs - 1;

                                    // PENGAMAN INDEKS (Biar gak crash)
                                    if (indeksKrs < 0 || indeksKrs >= listKrs.size()) {
                                        System.out.println("Pilihan KRS tidak valid!");
                                        break;
                                    }

                                    listKrs.remove(indeksKrs);
                                    System.out.println("Mata kuliah berhasil di-drop!");
                                    break;
                                }
                                case 2: {
                                    System.out.print("Pilih KRS yang mau diubah nilainya :  ");
                                    int pilihKrs = scan.nextInt();
                                    scan.nextLine(); // Clear buffer

                                    int indeksKrs = pilihKrs - 1;

                                    // PENGAMAN INDEKS (Biar gak crash)
                                    if (indeksKrs < 0 || indeksKrs >= listKrs.size()) {
                                        System.out.println("Pilihan KRS tidak valid!");
                                        break;
                                    }

                                    System.out.print("Input Nilai Baru : ");
                                    float nilaiBaru = scan.nextFloat();
                                    scan.nextLine();

                                    listKrs.get(indeksKrs).setNilai(nilaiBaru);
                                    System.out.println("Nilai berhasil diperbaharui!");
                                    break;
                                }
                                default:
                                    System.out.println("Pilihan sub menu salah.");
                            }
                            break;
                        }
                    }
                    break;
                }
                case 4: {
                    System.out.println("Daftar Matakuliah");
                    for (int i = 0; i < listMataKuliah.size(); i++) {
                        System.out.print(i + 1 + ". ");
                        System.out.print(listMataKuliah.get(i).getKode() + ", ");
                        System.out.print(listMataKuliah.get(i).getNama() + ", ");
                        System.out.println(listMataKuliah.get(i).getStatus());
                    }
                    System.out.print("Pilih Matakuliah : ");
                    int pilihMatkul = scan.nextInt();
                    scan.nextLine();
                    int indeksMataKuliah = pilihMatkul - 1;
                    if (indeksMataKuliah < 0 || indeksMataKuliah >= listMataKuliah.size()) {
                        System.out.println("Pilihan matakuliah tidak valid!");
                        break;
                    }
                    MataKuliah matkulDipilih = listMataKuliah.get(indeksMataKuliah);
                    for (int i = 0; i < listKrs.size(); i++) {
                        if (listKrs.get(i).getMatakuliah().getKode().equals(matkulDipilih.getKode())) {
                            listKrs.get(i).printFormatNama();
                        }
                    }
                    break;
                }
                case 5: {
                    System.out.println("Daftar Mahasiswa");
                    for (int i = 0; i < listMahasiswa.size(); i++) {
                        System.out.print(i + 1 + ". ");
                        System.out.print(listMahasiswa.get(i).getNim() + ", ");
                        System.out.print(listMahasiswa.get(i).getNama() + ", ");
                        System.out.println(listMahasiswa.get(i).isStatus());
                    }
                    System.out.print("Pilih Mahasiswa: ");
                    int pilihMahasiswa = scan.nextInt();
                    scan.nextLine();
                    int indeksMahasiswa = pilihMahasiswa - 1;
                    if (indeksMahasiswa < 0 || indeksMahasiswa >= listMahasiswa.size()) {
                        System.out.println("Pilihan mahasiswa tidak valid!");
                        break;
                    }
                    Mahasiswa mhsDipilih = listMahasiswa.get(indeksMahasiswa);
                    for (int i = 0; i < listKrs.size(); i++) {
                        if (listKrs.get(i).getMahasiswa().getNim().equals(mhsDipilih.getNim())) {
                            listKrs.get(i).printFormatKode();
                        }
                    }
                    break;
                }
                case 6: {
                    System.out.println("1. Tampilkan");
                    System.out.println("2. Tambah");
                    System.out.println("3. Edit");
                    System.out.println("4. Delete");
                    System.out.println("5. Hitung Gaji");
                    System.out.print("Pilih Sub Menu: ");
                    int pilihKaryawan = scan.nextInt();
                    scan.nextLine(); // Clear buffer

                    switch (pilihKaryawan) {
                        case 1: {
                            System.out.println("Daftar Karyawan:");
                            for (int i = 0; i < listKaryawan.size(); i++) {
                                Karyawan k = listKaryawan.get(i);
                                System.out.println((i + 1) + ". NIK: " + k.getNik() + " | Tipe: " + k.getUsertype()
                                        + " | Email: " + k.getEmail());
                            }
                            break;
                        }
                        case 2: {
                            System.out.println("1. Dosen Tetap  2. Dosen Honorer  3. Staff");
                            System.out.print("Pilih Tipe: ");
                            int tipe = scan.nextInt();
                            scan.nextLine();
                            System.out.print("Email: ");
                            String email = scan.nextLine();
                            System.out.print("Password: ");
                            String pass = scan.nextLine();
                            System.out.print("Status Aktif (true/false): ");
                            boolean status = scan.nextBoolean();
                            scan.nextLine();
                            System.out.print("NIK: ");
                            String nik = scan.nextLine();

                            if (tipe == 1) {
                                System.out.print("Gaji Pokok: ");
                                double gapok = scan.nextDouble();
                                System.out.print("Honor per SKS: ");
                                double honor = scan.nextDouble();
                                System.out.print("Total SKS: ");
                                int sks = scan.nextInt();
                                scan.nextLine();
                                listKaryawan.add(new DosenTetap(email, pass, status, UserType.DOSEN_TETAP, nik, gapok,
                                        honor, sks));
                            } else if (tipe == 2) {
                                System.out.print("Honor per SKS: ");
                                double honor = scan.nextDouble();
                                System.out.print("Total SKS: ");
                                int sks = scan.nextInt();
                                scan.nextLine();
                                listKaryawan.add(
                                        new DosenHonorer(email, pass, status, UserType.DOSEN_HONORER, nik, honor, sks));
                            } else if (tipe == 3) {
                                System.out.print("Gaji Pokok: ");
                                double gapok = scan.nextDouble();
                                scan.nextLine();
                                listKaryawan.add(new Staff(email, pass, status, UserType.STAFF, nik, gapok));
                            }
                            System.out.println("Karyawan ditambahkan.");
                            break;
                        }
                        case 3: {
                            System.out.print("Pilih nomor karyawan yang mau diedit: ");
                            int idx = scan.nextInt() - 1;
                            scan.nextLine();
                            if (idx >= 0 && idx < listKaryawan.size()) {
                                Karyawan k = listKaryawan.get(idx);
                                System.out.print("Email Baru: ");
                                String email = scan.nextLine();
                                System.out.print("Password Baru: ");
                                String pass = scan.nextLine();
                                System.out.print("Status (true/false): ");
                                boolean status = scan.nextBoolean();
                                scan.nextLine();
                                System.out.print("NIK Baru: ");
                                String nik = scan.nextLine();

                                if (k instanceof DosenTetap) {
                                    System.out.print("Gaji Pokok: ");
                                    double gapok = scan.nextDouble();
                                    System.out.print("Honor per SKS: ");
                                    double honor = scan.nextDouble();
                                    System.out.print("Total SKS: ");
                                    int sks = scan.nextInt();
                                    scan.nextLine();
                                    listKaryawan.set(idx, new DosenTetap(email, pass, status, UserType.DOSEN_TETAP, nik,
                                            gapok, honor, sks));
                                } else if (k instanceof DosenHonorer) {
                                    System.out.print("Honor per SKS: ");
                                    double honor = scan.nextDouble();
                                    System.out.print("Total SKS: ");
                                    int sks = scan.nextInt();
                                    scan.nextLine();
                                    listKaryawan.set(idx, new DosenHonorer(email, pass, status, UserType.DOSEN_HONORER,
                                            nik, honor, sks));
                                } else if (k instanceof Staff) {
                                    System.out.print("Gaji Pokok: ");
                                    double gapok = scan.nextDouble();
                                    scan.nextLine();
                                    listKaryawan.set(idx, new Staff(email, pass, status, UserType.STAFF, nik, gapok));
                                }
                                System.out.println("Karyawan berhasil diperbarui.");
                            } else {
                                System.out.println("Indeks karyawan tidak valid.");
                            }
                            break;
                        }
                        case 4: {
                            System.out.print("Pilih nomor karyawan yang mau dihapus: ");
                            int idx = scan.nextInt() - 1;
                            scan.nextLine();
                            if (idx >= 0 && idx < listKaryawan.size()) {
                                listKaryawan.remove(idx);
                                System.out.println("Karyawan berhasil dihapus.");
                            } else {
                                System.out.println("Indeks tidak valid.");
                            }
                            break;
                        }
                        case 5: {
                            System.out.print("Masukkan NIK Karyawan: ");
                            String cariNik = scan.nextLine();
                            boolean ketemu = false;
                            for (Karyawan k : listKaryawan) {
                                if (k.getNik().equals(cariNik)) {
                                    System.out.println("Gaji Total (" + k.getUsertype() + ") : Rp " + k.hitungGaji());
                                    ketemu = true;
                                    break;
                                }
                            }
                            if (ketemu == false) {
                                System.out.println("Karyawan dengan NIK tersebut tidak ditemukan.");
                            }
                            break;
                        }
                    }
                    break;
                }
                case 0: {
                    System.exit(0);
                }
                default: {
                    break;
                }
            }
        }
    }

    public static void initDummyData() {
        Mahasiswa mhs1 = new Mahasiswa("gregorius@gmail.com", "gregorius", true, UserType.MAHASISWA, "1122037",
                "gregorius", 2022, 2027);
        Mahasiswa mhs2 = new Mahasiswa("jerri@gmail.com", "jerri", false, UserType.MAHASISWA, "1122038", "Jerri", 2022,
                2026);

        listKaryawan
                .add(new DosenHonorer("honorer1@gmail.com", "honorer1", true, UserType.DOSEN_HONORER, "110", 50000, 5));
        listKaryawan.add(
                new DosenHonorer("honorer2@gmail.com", "honorer2", false, UserType.DOSEN_HONORER, "111", 45000, 5));
        listKaryawan.add(
                new DosenTetap("tetap1@gmail.com", "tetap1", true, UserType.DOSEN_TETAP, "121", 2000000, 50000, 10));
        listKaryawan.add(
                new DosenTetap("tetap1@gmail.com", "tetap2", false, UserType.DOSEN_TETAP, "122", 1800000, 50000, 10));
        listKaryawan.add(new Staff("staff1@gmail.com", "staff1", true, UserType.STAFF, "131", 1700000));
        MataKuliah matkul1 = new MataKuliah("111", "Pbo", true);
        MataKuliah matkul2 = new MataKuliah("112", "Prak Pbo", false);
        listMahasiswa.add(mhs1);
        listMahasiswa.add(mhs2);
        listMataKuliah.add(matkul1);
        listMataKuliah.add(matkul2);
        listKrs.add(new KRS(mhs1, matkul1, 70));
        listKrs.add(new KRS(mhs1, matkul2, 67));
        listKrs.add(new KRS(mhs2, matkul1, 80));
        listKrs.add(new KRS(mhs2, matkul2, 73));
    }
}
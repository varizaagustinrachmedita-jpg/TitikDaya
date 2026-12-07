
package com.mycompany.titikdaya.model;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class DaftarSPKLU {

    private static final int KAPASITAS_MAKSIMAL = 30;
    private static final String FILE_DATA = "data_spklu.txt";

    private SPKLU[] daftar = new SPKLU[KAPASITAS_MAKSIMAL];
    private int jumlah = 0;

    public DaftarSPKLU() {
        if (Files.exists(Path.of(FILE_DATA))) {
            muatData();
        } else {
            isiDataAwal();
            simpanData();
        }
    }

    public boolean tambah(SPKLU s) {
        if (s == null || jumlah >= daftar.length) {
            return false;
        }

        daftar[jumlah] = s;
        jumlah++;
        simpanData();
        return true;
    }

    public boolean hapus(SPKLU s) {
        if (s == null) {
            return false;
        }

        for (int i = 0; i < jumlah; i++) {
            if (daftar[i] == s) {
                for (int j = i; j < jumlah - 1; j++) {
                    daftar[j] = daftar[j + 1];
                }

                daftar[jumlah - 1] = null;
                jumlah--;
                simpanData();
                return true;
            }
        }

        return false;
    }

    public SPKLU[] getSemua() {
        SPKLU[] semua = new SPKLU[jumlah];

        for (int i = 0; i < jumlah; i++) {
            semua[i] = daftar[i];
        }

        return semua;
    }

    private void isiDataAwal() {
        tambah(new SPKLU("SPKLU El's Coffee Roastery",
                "Jl. Soekarno Hatta (Bypass)", "Rajabasa", "Kafe"));
        tambah(new SPKLU("SPKLU Kantor PLN UP3 Tanjung Karang",
                "Jl. Diponegoro", "Enggal", "Kantor layanan PLN"));
        tambah(new SPKLU("SPKLU Hotel Holiday Inn",
                "Jl. Kamboja No. 1", "Tanjung Karang Timur",
                "Hotel, restoran, area parkir"));
        tambah(new SPKLU("SPKLU Aston Lampung City Hotel",
                "Jl. Gatot Subroto No. 81", "Teluk Betung Utara", "Hotel"));
        tambah(new SPKLU("SPKLU Kantor PLN UID Lampung",
                "Jl. Z.A. Pagar Alam", "Kedaton", "Kantor PLN"));
        tambah(new SPKLU("SPKLU IIB Darmajaya",
                "Jl. Z.A. Pagar Alam No. 93", "Kedaton", "Kampus"));
        tambah(new SPKLU("SPKLU Transmart Lampung",
                "Jl. Sultan Agung", "Way Halim", "Pusat perbelanjaan"));
        tambah(new SPKLU("SPKLU Mall Boemi Kedaton",
                "Jl. Teuku Umar No. 1", "Kedaton", "Pusat perbelanjaan"));
        tambah(new SPKLU("SPKLU Taman Santap Rumah Kayu",
                "Jl. Arif Rahman Hakim No. 45", "Kedaton", "Restoran"));
    }

    public int getJumlah() {
        return jumlah;
    }

    public SPKLU getByNomor(int nomor) {
        if (nomor < 1 || nomor > jumlah) {
            return null;
        }

        return daftar[nomor - 1];
    }

    public void tampilDaftar() {
        System.out.println("\n=== DAFTAR LOKASI SPKLU BANDAR LAMPUNG ===");

        for (int i = 0; i < jumlah; i++) {
            System.out.println((i + 1) + ". "
                    + daftar[i].getNama() + " ("
                    + daftar[i].getKecamatan() + ")");
        }
    }

    private boolean cocok(SPKLU s, String kunci) {
        return s.getNama().toLowerCase().contains(kunci)
                || s.getKecamatan().toLowerCase().contains(kunci);
    }

    public SPKLU[] cari(String kataKunci) {
        String kunci = kataKunci.toLowerCase().trim();
        List<SPKLU> hasil = new ArrayList<>();

        for (int i = 0; i < jumlah; i++) {
            if (cocok(daftar[i], kunci)) {
                hasil.add(daftar[i]);
            }
        }

        return hasil.toArray(new SPKLU[0]);
    }

    private void muatData() {
        try {
            List<String> baris = Files.readAllLines(
                    Path.of(FILE_DATA), StandardCharsets.UTF_8);

            for (String data : baris) {
                String[] bagian = data.split("\\|", -1);

                if (bagian.length == 4 && jumlah < daftar.length) {
                    daftar[jumlah] = new SPKLU(
                            bagian[0], bagian[1], bagian[2], bagian[3]);
                    jumlah++;
                }
            }
        } catch (IOException e) {
            System.out.println("Gagal membaca data: " + e.getMessage());
        }
    }

    public void simpanData() {
        List<String> baris = new ArrayList<>();

        for (int i = 0; i < jumlah; i++) {
            SPKLU s = daftar[i];

            baris.add(s.getNama() + "|" + s.getAlamat() + "|"
                    + s.getKecamatan() + "|" + s.getFasilitas());
        }

        try {
            Files.write(Path.of(FILE_DATA), baris,
                    StandardCharsets.UTF_8);
        } catch (IOException e) {
            System.out.println("Gagal menyimpan data: " + e.getMessage());
        }
    }
}

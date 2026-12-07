
package com.mycompany.titikdaya.controller;

import com.mycompany.titikdaya.model.DaftarSPKLU;
import com.mycompany.titikdaya.model.SPKLU;

public class SPKLUController {

    private final DaftarSPKLU data;

    public SPKLUController() {
        data = new DaftarSPKLU();
    }

    public SPKLU[] getSemua() {
        return data.getSemua();
    }

    public SPKLU[] cari(String kataKunci) {
        return data.cari(kataKunci);
    }

    public String tambah(String nama, String alamat,
            String kecamatan, String fasilitas) {

        nama = nama.trim();
        alamat = alamat.trim();
        kecamatan = kecamatan.trim();
        fasilitas = fasilitas.trim();

        if (nama.isEmpty() || alamat.isEmpty() || kecamatan.isEmpty()) {
            return "Nama, alamat, dan kecamatan wajib diisi!";
        }

        if (!kecamatan.matches("[\\p{L} ]+")) {
            return "Kecamatan tidak boleh mengandung angka atau simbol!";
        }

        if (namaSudahAda(nama, null)) {
            return "Lokasi dengan nama \"" + nama + "\" sudah ada.";
        }

        SPKLU baru = new SPKLU(nama, alamat, kecamatan, fasilitas);

        if (data.tambah(baru)) {
            return null;
        }

        return "Data sudah penuh, lokasi tidak bisa ditambahkan.";
    }

    public String ubah(SPKLU terpilih, String nama, String alamat,
            String kecamatan, String fasilitas) {

        if (terpilih == null) {
            return "Pilih dulu lokasi yang ingin diubah.";
        }

        nama = nama.trim();
        alamat = alamat.trim();
        kecamatan = kecamatan.trim();
        fasilitas = fasilitas.trim();

        if (nama.isEmpty() || alamat.isEmpty() || kecamatan.isEmpty()) {
            return "Nama, alamat, dan kecamatan wajib diisi!";
        }

        if (!kecamatan.matches("[\\p{L} ]+")) {
            return "Kecamatan tidak boleh mengandung angka atau simbol!";
        }

        if (namaSudahAda(nama, terpilih)) {
            return "Lokasi dengan nama \"" + nama + "\" sudah ada.";
        }

        terpilih.setNama(nama);
        terpilih.setAlamat(alamat);
        terpilih.setKecamatan(kecamatan);
        terpilih.setFasilitas(fasilitas);
        terpilih.perbaruiLinkMaps();

        data.simpanData();
        return null;
    }

    public boolean hapus(SPKLU lokasi) {
        return data.hapus(lokasi);
    }

    public SPKLU getByNomor(int nomor) {
        return data.getByNomor(nomor);
    }

    private boolean namaSudahAda(String nama, SPKLU kecuali) {
        for (SPKLU lokasi : data.getSemua()) {
            if (lokasi != kecuali
                    && lokasi.getNama().equalsIgnoreCase(nama)) {
                return true;
            }
        }
        return false;
    }
}

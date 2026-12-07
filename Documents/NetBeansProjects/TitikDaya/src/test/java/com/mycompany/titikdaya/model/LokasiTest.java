package com.mycompany.titikdaya.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LokasiTest {

    @Test
    void testConstructor() {
        Lokasi lokasi = new Lokasi(
                "SPKLU PLN",
                "Jl. Zainal Abidin",
                "Rajabasa"
        );

        assertEquals("SPKLU PLN", lokasi.getNama());
        assertEquals("Jl. Zainal Abidin", lokasi.getAlamat());
        assertEquals("Rajabasa", lokasi.getKecamatan());
    }

    @Test
    void testNamaKosong() {
        Lokasi lokasi = new Lokasi("", "Alamat", "Rajabasa");
        assertEquals("Tanpa Nama", lokasi.getNama());
    }

    @Test
    void testAlamatKosong() {
        Lokasi lokasi = new Lokasi("SPKLU", "", "Rajabasa");
        assertEquals("-", lokasi.getAlamat());
    }

    @Test
    void testKecamatanKosong() {
        Lokasi lokasi = new Lokasi("SPKLU", "Alamat", "");
        assertEquals("-", lokasi.getKecamatan());
    }

    @Test
    void testSetter() {
        Lokasi lokasi = new Lokasi("Lama", "Alamat Lama", "Rajabasa");

        lokasi.setNama("Baru");
        lokasi.setAlamat("Alamat Baru");
        lokasi.setKecamatan("Kedaton");

        assertEquals("Baru", lokasi.getNama());
        assertEquals("Alamat Baru", lokasi.getAlamat());
        assertEquals("Kedaton", lokasi.getKecamatan());
    }
}
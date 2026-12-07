
package com.mycompany.titikdaya.model;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DaftarSPKLUTest {

    @Test
    void testDataAwal() {
        DaftarSPKLU daftar = new DaftarSPKLU();
        assertTrue(daftar.getJumlah() > 0);
    }

    @Test
    void testTambah() {
        DaftarSPKLU daftar = new DaftarSPKLU();
        int awal = daftar.getJumlah();

        SPKLU lokasi = new SPKLU(
                "SPKLU Pengujian",
                "Jl. Test",
                "Rajabasa",
                "Parkir"
        );

        assertTrue(daftar.tambah(lokasi));
        assertEquals(awal + 1, daftar.getJumlah());

        assertTrue(daftar.hapus(lokasi));
    }

    @Test
    void testHapus() {
        DaftarSPKLU daftar = new DaftarSPKLU();

        SPKLU lokasi = new SPKLU(
                "SPKLU Pengujian Hapus",
                "Jl. Test",
                "Kedaton",
                "Parkir"
        );

        assertTrue(daftar.tambah(lokasi));
        assertTrue(daftar.hapus(lokasi));
        assertFalse(daftar.hapus(lokasi));
    }

    @Test
    void testGetSemua() {
        DaftarSPKLU daftar = new DaftarSPKLU();

        assertNotNull(daftar.getSemua());
        assertEquals(daftar.getJumlah(),
                daftar.getSemua().length);
    }

    @Test
    void testGetByNomor() {
        DaftarSPKLU daftar = new DaftarSPKLU();

        assertNotNull(daftar.getByNomor(1));
        assertNull(daftar.getByNomor(0));
        assertNull(daftar.getByNomor(-1));
    }

    @Test
    void testCari() {
        DaftarSPKLU daftar = new DaftarSPKLU();

        SPKLU[] hasil = daftar.cari("SPKLU");

        assertTrue(hasil.length > 0);
    }

    @Test
    void testCariTidakDitemukan() {
        DaftarSPKLU daftar = new DaftarSPKLU();

        SPKLU[] hasil = daftar.cari("TidakAda12345");

        assertEquals(0, hasil.length);
    }

    @Test
    void testKapasitasPenuh() {
        DaftarSPKLU daftar = new DaftarSPKLU();
        List<SPKLU> tambahan = new ArrayList<>();

        while (daftar.getJumlah() < 30) {
            SPKLU lokasi = new SPKLU(
                    "SPKLU Tambahan",
                    "Jl. Test",
                    "Rajabasa",
                    "Parkir"
            );

            assertTrue(daftar.tambah(lokasi));
            tambahan.add(lokasi);
        }

        assertEquals(30, daftar.getJumlah());

        assertFalse(daftar.tambah(new SPKLU(
                "SPKLU Melebihi Kapasitas",
                "Jl. Test",
                "Kedaton",
                "Parkir"
        )));

        for (SPKLU lokasi : tambahan) {
            assertTrue(daftar.hapus(lokasi));
        }
    }
}

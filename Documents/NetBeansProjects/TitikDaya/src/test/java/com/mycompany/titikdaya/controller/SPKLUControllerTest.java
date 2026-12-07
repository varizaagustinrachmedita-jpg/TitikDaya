package com.mycompany.titikdaya.controller;

import com.mycompany.titikdaya.model.SPKLU;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SPKLUControllerTest {

    @Test
    void testTambahBerhasil() {
        SPKLUController controller = new SPKLUController();
        String nama = "UJI CONTROLLER";

        String hasil = controller.tambah(
                nama, "Jl. Percobaan", "Rajabasa", "Parkir");

        assertNull(hasil);

        SPKLU[] data = controller.cari(nama);
        assertTrue(data.length > 0);

        controller.hapus(data[0]);
    }

    @Test
    void testNamaKosong() {
        SPKLUController controller = new SPKLUController();

        String hasil = controller.tambah(
                "", "Alamat", "Rajabasa", "Parkir");

        assertNotNull(hasil);
    }

    @Test
    void testKecamatanTidakValid() {
        SPKLUController controller = new SPKLUController();

        String hasil = controller.tambah(
                "Lokasi Uji", "Alamat", "Rajabasa123", "Parkir");

        assertNotNull(hasil);
    }

    @Test
    void testUbahTanpaMemilihLokasi() {
        SPKLUController controller = new SPKLUController();

        String hasil = controller.ubah(
                null, "Nama", "Alamat", "Rajabasa", "Parkir");

        assertNotNull(hasil);
    }

    @Test
    void testHapusDataKosong() {
        SPKLUController controller = new SPKLUController();

        assertFalse(controller.hapus(null));
    }

    @Test
    void testDaftarTidakKosong() {
        SPKLUController controller = new SPKLUController();

        assertTrue(controller.getSemua().length > 0);
    }
}
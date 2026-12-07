package com.mycompany.titikdaya.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SPKLUTest {

    @Test
    void testConstructor() {
        SPKLU spklu = new SPKLU(
                "SPKLU PLN",
                "Jl. Zainal Abidin",
                "Rajabasa",
                "Toilet dan minimarket"
        );

        assertEquals("SPKLU PLN", spklu.getNama());
        assertEquals("Jl. Zainal Abidin", spklu.getAlamat());
        assertEquals("Rajabasa", spklu.getKecamatan());
        assertEquals("Toilet dan minimarket", spklu.getFasilitas());
    }

    @Test
    void testFasilitasKosong() {
        SPKLU spklu = new SPKLU("SPKLU A", "Alamat A", "Kedaton", "");

        assertEquals("-", spklu.getFasilitas());
    }

    @Test
    void testFasilitasNull() {
        SPKLU spklu = new SPKLU("SPKLU A", "Alamat A", "Kedaton", null);

        assertEquals("-", spklu.getFasilitas());
    }

    @Test
    void testLinkMaps() {
        SPKLU spklu = new SPKLU("SPKLU PLN", "Alamat A", "Rajabasa", "Parkir");

        assertTrue(spklu.getLinkMaps().contains("SPKLU+PLN"));
        assertTrue(spklu.getLinkMaps().startsWith(
                "https://www.google.com/maps/search/"));
    }

    @Test
    void testPerbaruiLinkMaps() {
        SPKLU spklu = new SPKLU("SPKLU Lama", "Alamat A", "Rajabasa", "Parkir");

        spklu.setNama("SPKLU Baru");
        spklu.perbaruiLinkMaps();

        assertTrue(spklu.getLinkMaps().contains("SPKLU+Baru"));
    }
}
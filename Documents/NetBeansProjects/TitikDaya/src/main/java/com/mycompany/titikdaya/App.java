package com.mycompany.titikdaya;

import java.util.Optional;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * Tampilan GUI (JavaFX) aplikasi TitikDaya.
 * Memakai base code: Lokasi, SPKLU, dan DaftarSPKLU dari tugas sebelumnya.
 * Fitur: cari, lihat detail, tambah, ubah, hapus, dan buka Google Maps.
 * Tema: biru tua dan hijau dengan sudut membulat.
 */
public class App extends Application {

    // ===== Warna tema (ubah di sini kalau ingin ganti warna) =====
    private static final String BIRU_TUA = "#0B2545";
    private static final String BIRU = "#13315C";
    private static final String BIRU_HOVER = "#1D4E89";
    private static final String HIJAU = "#2E9E5B";
    private static final String HIJAU_HOVER = "#1F7A45";
    private static final String HIJAU_MUDA = "#A8E6BE";
    private static final String LATAR = "#E9F3EC";
    private static final String PANEL = "#F3F9F5";

    // Object dari base code
    private DaftarSPKLU data = new DaftarSPKLU();
    private SPKLU[] tampil;          // lokasi yang sedang tampil di daftar
    private SPKLU terpilih;          // lokasi yang sedang dipilih (untuk detail/ubah/hapus)
    private String filterAktif = ""; // kata kunci pencarian yang sedang dipakai ("" = semua)

    // Komponen GUI
    private TextField tfCari = new TextField();
    private TextField tfNomor = new TextField();
    private TextField tfNama = new TextField();
    private TextField tfAlamat = new TextField();
    private TextField tfKecamatan = new TextField();
    private TextField tfFasilitas = new TextField();
    private ListView<String> listLokasi = new ListView<>();
    private TextArea areaDetail = new TextArea();
    private Label lblStatus = new Label();
    private Button btnMaps = new Button("Buka Google Maps");

    private static final String TEKS_AWAL = "Pilih lokasi dari daftar untuk melihat detailnya.";

    @Override
    public void start(Stage stage) {

        // ===== Header =====
        Label lblJudul = new Label("TitikDaya - Lokasi SPKLU Bandar Lampung");
        lblJudul.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: white;");
        Label lblSub = new Label("Sistem Informasi Lokasi Pengisian Daya Kendaraan Listrik");
        lblSub.setStyle("-fx-font-size: 13px; -fx-text-fill: " + HIJAU_MUDA + ";");
        VBox judulBox = new VBox(3, lblJudul, lblSub);
        Region pengisi = new Region();
        HBox.setHgrow(pengisi, Priority.ALWAYS);
        Button btnKeluar = new Button("Keluar");
        gayaTombolKeluar(btnKeluar);
        HBox header = new HBox(10, judulBox, pengisi, btnKeluar);
        header.setAlignment(Pos.CENTER_LEFT);
        header.setPadding(new Insets(18, 28, 18, 28));
        header.setStyle("-fx-background-color: linear-gradient(to right, "
                + BIRU_TUA + ", " + BIRU + "); -fx-background-radius: 30;");

        // ===== Kartu kiri: pencarian + daftar =====
        Label lblCari = new Label("Cari lokasi (nama / kecamatan)");
        gayaJudulBagian(lblCari);
        tfCari.setPromptText("contoh: kedaton");
        tfCari.setPrefWidth(210);
        gayaIsian(tfCari);
        Button btnCari = new Button("Cari");
        gayaTombol(btnCari, HIJAU, HIJAU_HOVER);
        Button btnSemua = new Button("Tampilkan Semua");
        gayaTombolGaris(btnSemua, BIRU);
        HBox barisCari = new HBox(8, tfCari, btnCari, btnSemua);
        barisCari.setAlignment(Pos.CENTER_LEFT);

        lblStatus.setStyle("-fx-text-fill: " + HIJAU_HOVER + "; -fx-font-weight: bold;");

        listLokasi.setPrefHeight(190);
        listLokasi.setStyle("-fx-background-color: " + PANEL + "; -fx-background-radius: 18;"
                + " -fx-padding: 6; -fx-control-inner-background: " + PANEL + ";"
                + " -fx-control-inner-background-alt: #E6F2EB;"
                + " -fx-selection-bar: " + HIJAU + "; -fx-selection-bar-non-focused: " + HIJAU + ";");

        Label lblNomor = new Label("Nomor lokasi:");
        gayaJudulBagian(lblNomor);
        tfNomor.setPromptText("angka");
        tfNomor.setPrefWidth(80);
        gayaIsian(tfNomor);
        Button btnDetail = new Button("Lihat Detail");
        gayaTombol(btnDetail, BIRU, BIRU_HOVER);
        HBox barisNomor = new HBox(8, lblNomor, tfNomor, btnDetail);
        barisNomor.setAlignment(Pos.CENTER_LEFT);

        VBox kiri = new VBox(8, lblCari, barisCari, lblStatus, listLokasi, barisNomor);
        kiri.setPrefWidth(450);
        gayaKartu(kiri);

        // ===== Kartu kanan: detail lokasi =====
        Label lblDetail = new Label("Detail lokasi");
        gayaJudulBagian(lblDetail);
        areaDetail.setEditable(false);
        areaDetail.setWrapText(true);
        areaDetail.setPrefHeight(190);
        areaDetail.setText(TEKS_AWAL);
        areaDetail.setStyle("-fx-background-color: " + PANEL + "; -fx-background-radius: 18;"
                + " -fx-padding: 8; -fx-control-inner-background: " + PANEL + ";"
                + " -fx-text-fill: " + BIRU_TUA + ";");
        gayaTombol(btnMaps, HIJAU, HIJAU_HOVER);
        btnMaps.setDisable(true);

        VBox kanan = new VBox(8, lblDetail, areaDetail, btnMaps);
        kanan.setPrefWidth(400);
        gayaKartu(kanan);

        HBox kolom = new HBox(20, kiri, kanan);

        // ===== Kartu form kelola lokasi (GridPane) =====
        Label lblForm = new Label("Kelola lokasi (tambah / ubah / hapus)");
        lblForm.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: " + BIRU_TUA + ";");
        Label lblPetunjuk = new Label(
                "Untuk mengubah atau menghapus: pilih lokasi di daftar, lalu data akan muncul di form ini.");
        lblPetunjuk.setStyle("-fx-text-fill: #5B7A68;");

        tfNama.setPromptText("contoh: SPKLU Contoh Mall");
        tfAlamat.setPromptText("contoh: Jl. Contoh No. 1");
        tfKecamatan.setPromptText("contoh: Kedaton");
        tfFasilitas.setPromptText("contoh: Toilet, Mushola (boleh kosong)");
        TextField[] isian = {tfNama, tfAlamat, tfKecamatan, tfFasilitas};
        for (int i = 0; i < isian.length; i++) {
            isian[i].setPrefWidth(290);
            gayaIsian(isian[i]);
        }

        Button btnTambah = new Button("Tambah");
        gayaTombol(btnTambah, HIJAU, HIJAU_HOVER);
        Button btnUbah = new Button("Ubah");
        gayaTombol(btnUbah, BIRU, BIRU_HOVER);
        Button btnHapus = new Button("Hapus");
        gayaTombol(btnHapus, BIRU_TUA, "#000000");
        Button btnBersih = new Button("Kosongkan Form");
        gayaTombolGaris(btnBersih, HIJAU);
        HBox barisTombol = new HBox(10, btnTambah, btnUbah, btnHapus, btnBersih);

        GridPane form = new GridPane();
        form.setHgap(10);
        form.setVgap(10);
        form.add(labelForm("Nama SPKLU"), 0, 0);
        form.add(tfNama, 1, 0);
        form.add(labelForm("Alamat"), 2, 0);
        form.add(tfAlamat, 3, 0);
        form.add(labelForm("Kecamatan"), 0, 1);
        form.add(tfKecamatan, 1, 1);
        form.add(labelForm("Fasilitas"), 2, 1);
        form.add(tfFasilitas, 3, 1);
        form.add(barisTombol, 1, 2, 3, 1);

        VBox kartuForm = new VBox(8, lblForm, lblPetunjuk, form);
        gayaKartu(kartuForm);

        // ===== Event Handling (setOnAction) =====
        btnCari.setOnAction(e -> aksiCari());
        btnSemua.setOnAction(e -> {
            tfCari.clear();
            filterAktif = "";
            refreshDaftar();
        });
        btnDetail.setOnAction(e -> aksiDetail());
        btnTambah.setOnAction(e -> aksiTambah());
        btnUbah.setOnAction(e -> aksiUbah());
        btnHapus.setOnAction(e -> aksiHapus());
        btnBersih.setOnAction(e -> bersihkanForm());
        btnKeluar.setOnAction(e -> aksiKeluar(stage));
        btnMaps.setOnAction(e -> {
            if (terpilih != null) {
                getHostServices().showDocument(terpilih.getLinkMaps());
            }
        });
        // Klik salah satu baris di daftar -> tampilkan detail
        listLokasi.setOnMouseClicked(e -> {
            int idx = listLokasi.getSelectionModel().getSelectedIndex();
            if (tampil != null && idx >= 0 && idx < tampil.length) {
                tampilDetail(tampil[idx]);
            }
        });

        // ===== Susun semua ke dalam layout utama =====
        VBox root = new VBox(16, header, kolom, kartuForm);
        root.setPadding(new Insets(20));
        root.setStyle("-fx-background-color: " + LATAR + "; -fx-font-family: 'Segoe UI', Arial;");

        ScrollPane gulir = new ScrollPane(root);
        gulir.setFitToWidth(true);
        gulir.setStyle("-fx-background: " + LATAR + "; -fx-background-color: " + LATAR + ";");

        refreshDaftar();

        Scene scene = new Scene(gulir, 960, 740);
        stage.setTitle("TitikDaya");
        stage.setScene(scene);
        stage.show();
    }

    // ===== Gaya tampilan (warna dan bentuk membulat) =====

    // Kartu putih dengan sudut membulat dan bayangan halus
    private void gayaKartu(VBox kartu) {
        kartu.setPadding(new Insets(16));
        kartu.setStyle("-fx-background-color: white; -fx-background-radius: 26;"
                + " -fx-effect: dropshadow(gaussian, rgba(11,37,69,0.20), 14, 0, 0, 3);");
    }

    // Tombol berbentuk pil (lonjong) dengan warna isi
    private void gayaTombol(Button b, String warna, String warnaHover) {
        String dasar = "-fx-background-radius: 24; -fx-font-weight: bold; -fx-font-size: 13px;"
                + " -fx-padding: 8 22 8 22; -fx-cursor: hand; -fx-text-fill: white;";
        String normal = dasar + " -fx-background-color: " + warna + ";";
        String hover = dasar + " -fx-background-color: " + warnaHover + ";";
        b.setStyle(normal);
        b.setOnMouseEntered(e -> b.setStyle(hover));
        b.setOnMouseExited(e -> b.setStyle(normal));
    }

    // Tombol berbentuk pil dengan garis tepi (isi putih)
    private void gayaTombolGaris(Button b, String warna) {
        String dasar = "-fx-background-radius: 24; -fx-border-radius: 24; -fx-border-width: 2;"
                + " -fx-border-color: " + warna + "; -fx-font-weight: bold; -fx-font-size: 13px;"
                + " -fx-padding: 6 20 6 20; -fx-cursor: hand;";
        String normal = dasar + " -fx-background-color: white; -fx-text-fill: " + warna + ";";
        String hover = dasar + " -fx-background-color: " + warna + "; -fx-text-fill: white;";
        b.setStyle(normal);
        b.setOnMouseEntered(e -> b.setStyle(hover));
        b.setOnMouseExited(e -> b.setStyle(normal));
    }

    // Tombol Keluar di header (garis hijau muda, isi transparan)
    private void gayaTombolKeluar(Button b) {
        String dasar = "-fx-background-radius: 24; -fx-border-radius: 24; -fx-border-width: 2;"
                + " -fx-border-color: " + HIJAU_MUDA + "; -fx-font-weight: bold; -fx-font-size: 13px;"
                + " -fx-padding: 6 22 6 22; -fx-cursor: hand;";
        String normal = dasar + " -fx-background-color: transparent; -fx-text-fill: " + HIJAU_MUDA + ";";
        String hover = dasar + " -fx-background-color: " + HIJAU_MUDA + "; -fx-text-fill: " + BIRU_TUA + ";";
        b.setStyle(normal);
        b.setOnMouseEntered(e -> b.setStyle(hover));
        b.setOnMouseExited(e -> b.setStyle(normal));
    }

    // Kolom isian berbentuk lonjong
    private void gayaIsian(TextField tf) {
        tf.setStyle("-fx-background-color: white; -fx-background-radius: 22;"
                + " -fx-border-color: #B7D8C4; -fx-border-radius: 22; -fx-border-width: 1.5;"
                + " -fx-padding: 7 16 7 16; -fx-font-size: 13px; -fx-text-fill: " + BIRU_TUA + ";");
    }

    private void gayaJudulBagian(Label l) {
        l.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: " + BIRU_TUA + ";");
    }

    private Label labelForm(String teks) {
        Label l = new Label(teks);
        gayaJudulBagian(l);
        return l;
    }

    // ===== Logika tombol =====

    private void aksiCari() {
        String kunci = tfCari.getText().trim();

        // Validasi: kolom cari tidak boleh kosong
        if (kunci.isEmpty()) {
            tampilAlert(AlertType.WARNING, "Peringatan",
                    "Kolom pencarian belum diisi. Ketik nama lokasi atau kecamatan.");
            return;
        }

        filterAktif = kunci;
        refreshDaftar();
        if (tampil.length == 0) {
            tampilAlert(AlertType.INFORMATION, "Hasil Pencarian",
                    "Data tidak tersedia untuk kata kunci \"" + kunci + "\".");
        }
    }

    private void aksiDetail() {
        String teks = tfNomor.getText().trim();

        // Validasi: kolom nomor tidak boleh kosong
        if (teks.isEmpty()) {
            tampilAlert(AlertType.WARNING, "Peringatan",
                    "Kolom nomor lokasi belum diisi.");
            return;
        }

        // try-catch: jika yang diketik bukan angka
        try {
            int nomor = Integer.parseInt(teks);
            if (tampil == null || nomor < 1 || nomor > tampil.length) {
                tampilAlert(AlertType.ERROR, "Nomor Tidak Valid",
                        "Nomor lokasi harus antara 1 sampai "
                        + (tampil == null ? 0 : tampil.length) + ".");
            } else {
                tampilDetail(tampil[nomor - 1]);
            }
        } catch (NumberFormatException ex) {
            tampilAlert(AlertType.ERROR, "Format Salah",
                    "Nomor lokasi harus berupa angka.");
        }
    }

    // CREATE: tambah lokasi baru
    private void aksiTambah() {
        String nama = tfNama.getText().trim();
        String alamat = tfAlamat.getText().trim();
        String kecamatan = tfKecamatan.getText().trim();
        String fasilitas = tfFasilitas.getText().trim();

        // Validasi: nama, alamat, dan kecamatan wajib diisi
        if (nama.isEmpty() || alamat.isEmpty() || kecamatan.isEmpty()) {
            tampilAlert(AlertType.WARNING, "Peringatan",
                    "Nama, alamat, dan kecamatan wajib diisi!");
            return;
        }

        // Validasi: nama tidak boleh sama dengan lokasi yang sudah ada
        if (namaSudahAda(nama, null)) {
            tampilAlert(AlertType.WARNING, "Peringatan",
                    "Lokasi dengan nama \"" + nama + "\" sudah ada.");
            return;
        }

        SPKLU baru = new SPKLU(nama, alamat, kecamatan, fasilitas);
        if (data.tambah(baru)) {
            tfCari.clear();
            filterAktif = "";
            refreshDaftar();
            bersihkanForm();
            tampilAlert(AlertType.INFORMATION, "Berhasil",
                    "Lokasi \"" + nama + "\" berhasil ditambahkan.");
        } else {
            tampilAlert(AlertType.ERROR, "Gagal",
                    "Data sudah penuh, lokasi tidak bisa ditambahkan.");
        }
    }

    // UPDATE: ubah data lokasi yang sedang dipilih (memakai setter)
    private void aksiUbah() {
        if (terpilih == null) {
            tampilAlert(AlertType.WARNING, "Peringatan",
                    "Pilih dulu lokasi yang ingin diubah dari daftar.");
            return;
        }

        String nama = tfNama.getText().trim();
        String alamat = tfAlamat.getText().trim();
        String kecamatan = tfKecamatan.getText().trim();
        String fasilitas = tfFasilitas.getText().trim();

        if (nama.isEmpty() || alamat.isEmpty() || kecamatan.isEmpty()) {
            tampilAlert(AlertType.WARNING, "Peringatan",
                    "Nama, alamat, dan kecamatan wajib diisi!");
            return;
        }

        if (namaSudahAda(nama, terpilih)) {
            tampilAlert(AlertType.WARNING, "Peringatan",
                    "Lokasi lain dengan nama \"" + nama + "\" sudah ada.");
            return;
        }

        terpilih.setNama(nama);
        terpilih.setAlamat(alamat);
        terpilih.setKecamatan(kecamatan);
        terpilih.setFasilitas(fasilitas);
        terpilih.perbaruiLinkMaps(); // tautan Maps ikut menyesuaikan nama baru

        refreshDaftar();
        tampilDetail(terpilih);
        tampilAlert(AlertType.INFORMATION, "Berhasil",
                "Data lokasi berhasil diubah.");
    }

    // DELETE: hapus lokasi yang sedang dipilih (dengan konfirmasi)
    private void aksiHapus() {
        if (terpilih == null) {
            tampilAlert(AlertType.WARNING, "Peringatan",
                    "Pilih dulu lokasi yang ingin dihapus dari daftar.");
            return;
        }

        Alert konfirmasi = new Alert(AlertType.CONFIRMATION);
        konfirmasi.setTitle("Konfirmasi Hapus");
        konfirmasi.setHeaderText(null);
        konfirmasi.setContentText("Yakin ingin menghapus \"" + terpilih.getNama() + "\"?");
        Optional<ButtonType> jawaban = konfirmasi.showAndWait();

        if (jawaban.isPresent() && jawaban.get() == ButtonType.OK) {
            String namaDihapus = terpilih.getNama();
            if (data.hapus(terpilih)) {
                bersihkanForm();
                refreshDaftar();
                tampilAlert(AlertType.INFORMATION, "Berhasil",
                        "Lokasi \"" + namaDihapus + "\" berhasil dihapus.");
            } else {
                tampilAlert(AlertType.ERROR, "Gagal", "Lokasi tidak ditemukan.");
            }
        }
    }

    // KELUAR: tutup aplikasi (dengan konfirmasi)
    private void aksiKeluar(Stage stage) {
        Alert konfirmasi = new Alert(AlertType.CONFIRMATION);
        konfirmasi.setTitle("Keluar");
        konfirmasi.setHeaderText(null);
        konfirmasi.setContentText("Yakin ingin keluar dari aplikasi?");
        Optional<ButtonType> jawaban = konfirmasi.showAndWait();

        if (jawaban.isPresent() && jawaban.get() == ButtonType.OK) {
            stage.close();
        }
    }

    // ===== Method bantu =====

    // Mengecek apakah sudah ada lokasi lain dengan nama yang sama
    private boolean namaSudahAda(String nama, SPKLU kecuali) {
        SPKLU[] semua = data.getSemua();
        for (int i = 0; i < semua.length; i++) {
            if (semua[i] != kecuali && semua[i].getNama().equalsIgnoreCase(nama)) {
                return true;
            }
        }
        return false;
    }

    // Memuat ulang daftar sesuai filter pencarian yang sedang aktif
    private void refreshDaftar() {
        if (filterAktif.isEmpty()) {
            tampilkanDaftar(data.getSemua());
        } else {
            tampilkanDaftar(data.cari(filterAktif));
        }
    }

    private void tampilkanDaftar(SPKLU[] daftar) {
        tampil = daftar;
        listLokasi.getItems().clear();
        for (int i = 0; i < daftar.length; i++) {
            listLokasi.getItems().add((i + 1) + ". " + daftar[i].getNama()
                    + " (" + daftar[i].getKecamatan() + ")");
        }
        lblStatus.setText("Menampilkan " + daftar.length + " lokasi");
    }

    // Menampilkan detail lokasi dan mengisi form dengan datanya (siap diubah / dihapus)
    private void tampilDetail(SPKLU s) {
        terpilih = s;
        areaDetail.setText("Nama      : " + s.getNama()
                + "\nAlamat    : " + s.getAlamat()
                + "\nKecamatan : " + s.getKecamatan()
                + "\nFasilitas : " + s.getFasilitas()
                + "\n\nGoogle Maps:\n" + s.getLinkMaps());
        btnMaps.setDisable(false);

        tfNama.setText(s.getNama());
        tfAlamat.setText(s.getAlamat());
        tfKecamatan.setText(s.getKecamatan());
        if (s.getFasilitas().equals("-")) {
            tfFasilitas.setText("");
        } else {
            tfFasilitas.setText(s.getFasilitas());
        }
    }

    // Mengosongkan form dan membatalkan pilihan lokasi
    private void bersihkanForm() {
        tfNama.clear();
        tfAlamat.clear();
        tfKecamatan.clear();
        tfFasilitas.clear();
        terpilih = null;
        areaDetail.setText(TEKS_AWAL);
        btnMaps.setDisable(true);
        listLokasi.getSelectionModel().clearSelection();
    }

    private void tampilAlert(AlertType tipe, String judul, String pesan) {
        Alert alert = new Alert(tipe);
        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

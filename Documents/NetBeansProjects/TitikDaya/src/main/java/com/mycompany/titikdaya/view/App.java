
package com.mycompany.titikdaya.view;

import com.mycompany.titikdaya.model.SPKLU;
import com.mycompany.titikdaya.controller.SPKLUController;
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

public class App extends Application {

    // Konstanta warna tampilan
    private static final String BIRU_TUA = "#0B2545";
    private static final String BIRU = "#13315C";
    private static final String BIRU_HOVER = "#1D4E89";
    private static final String HIJAU = "#2E9E5B";
    private static final String HIJAU_HOVER = "#1F7A45";
    private static final String HIJAU_MUDA = "#A8E6BE";
    private static final String LATAR = "#E9F3EC";
    private static final String PANEL = "#F3F9F5";
    private static final String TEKS_AWAL =
            "Pilih lokasi dari daftar untuk melihat detailnya.";

    // Controller
    private final SPKLUController controller = new SPKLUController();

    // Data tampilan
    private SPKLU[] tampil;
    private SPKLU terpilih;
    private String filterAktif = "";

    // Komponen GUI
    private final TextField tfCari = new TextField();
    private final TextField tfNomor = new TextField();
    private final TextField tfNama = new TextField();
    private final TextField tfAlamat = new TextField();
    private final TextField tfKecamatan = new TextField();
    private final TextField tfFasilitas = new TextField();

    private final ListView<String> listLokasi = new ListView<>();
    private final TextArea areaDetail = new TextArea();
    private final Label lblStatus = new Label();
    private final Button btnMaps = new Button("Buka Google Maps");

    @Override
    public void start(Stage stage) {

        // Header
        Label lblJudul = new Label(
                "TitikDaya - Lokasi SPKLU Bandar Lampung");
        lblJudul.setStyle(
                "-fx-font-size: 24px; -fx-font-weight: bold; "
                + "-fx-text-fill: white;");

        Label lblSub = new Label(
                "Sistem Informasi Lokasi Pengisian Daya Kendaraan Listrik");
        lblSub.setStyle(
                "-fx-font-size: 13px; -fx-text-fill: " + HIJAU_MUDA + ";");

        VBox judulBox = new VBox(3, lblJudul, lblSub);
        Region pengisi = new Region();
        HBox.setHgrow(pengisi, Priority.ALWAYS);

        HBox header = new HBox(10, judulBox, pengisi);
        header.setAlignment(Pos.CENTER_LEFT);
        header.setPadding(new Insets(18, 28, 18, 28));
        header.setStyle(
                "-fx-background-color: linear-gradient(to right, "
                + BIRU_TUA + ", " + BIRU + "); "
                + "-fx-background-radius: 30;");

        // Bagian pencarian dan daftar lokasi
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

        lblStatus.setStyle(
                "-fx-text-fill: " + HIJAU_HOVER
                + "; -fx-font-weight: bold;");

        listLokasi.setPrefHeight(190);
        listLokasi.setStyle(
                "-fx-background-color: " + PANEL
                + "; -fx-background-radius: 18;"
                + " -fx-padding: 6;"
                + " -fx-control-inner-background: " + PANEL + ";"
                + " -fx-control-inner-background-alt: #E6F2EB;"
                + " -fx-selection-bar: " + HIJAU
                + "; -fx-selection-bar-non-focused: " + HIJAU + ";");

        Label lblNomor = new Label("Nomor lokasi:");
        gayaJudulBagian(lblNomor);

        tfNomor.setPromptText("angka");
        tfNomor.setPrefWidth(80);
        gayaIsian(tfNomor);

        Button btnDetail = new Button("Lihat Detail");
        gayaTombol(btnDetail, BIRU, BIRU_HOVER);

        HBox barisNomor = new HBox(8, lblNomor, tfNomor, btnDetail);
        barisNomor.setAlignment(Pos.CENTER_LEFT);

        VBox kiri = new VBox(
                8, lblCari, barisCari, lblStatus, listLokasi, barisNomor);
        kiri.setPrefWidth(450);
        gayaKartu(kiri);

        // Bagian detail lokasi
        Label lblDetail = new Label("Detail lokasi");
        gayaJudulBagian(lblDetail);

        areaDetail.setEditable(false);
        areaDetail.setWrapText(true);
        areaDetail.setPrefHeight(190);
        areaDetail.setText(TEKS_AWAL);
        areaDetail.setStyle(
                "-fx-background-color: " + PANEL
                + "; -fx-background-radius: 18;"
                + " -fx-padding: 8;"
                + " -fx-control-inner-background: " + PANEL + ";"
                + " -fx-text-fill: " + BIRU_TUA + ";");

        gayaTombol(btnMaps, HIJAU, HIJAU_HOVER);
        btnMaps.setDisable(true);

        VBox kanan = new VBox(8, lblDetail, areaDetail, btnMaps);
        kanan.setPrefWidth(400);
        gayaKartu(kanan);

        HBox kolom = new HBox(20, kiri, kanan);

        // Form pengelolaan lokasi
        Label lblForm = new Label(
                "Kelola lokasi (tambah / ubah / hapus)");
        lblForm.setStyle(
                "-fx-font-size: 16px; -fx-font-weight: bold; "
                + "-fx-text-fill: " + BIRU_TUA + ";");

        Label lblPetunjuk = new Label(
                "Untuk mengubah atau menghapus: pilih lokasi di daftar, "
                + "lalu data akan muncul di form ini.");
        lblPetunjuk.setStyle("-fx-text-fill: #5B7A68;");

        tfNama.setPromptText("contoh: SPKLU Contoh Mall");
        tfAlamat.setPromptText("contoh: Jl. Contoh No. 1");
        tfKecamatan.setPromptText("contoh: Kedaton");
        tfFasilitas.setPromptText(
                "contoh: Toilet, Mushola (boleh kosong)");

        TextField[] isian = {
            tfNama, tfAlamat, tfKecamatan, tfFasilitas
        };

        for (TextField field : isian) {
            field.setPrefWidth(290);
            gayaIsian(field);
        }

        Button btnTambah = new Button("Tambah");
        gayaTombol(btnTambah, HIJAU, HIJAU_HOVER);

        Button btnUbah = new Button("Ubah");
        gayaTombol(btnUbah, BIRU, BIRU_HOVER);

        Button btnHapus = new Button("Hapus");
        gayaTombol(btnHapus, BIRU_TUA, "#000000");

        Button btnBersih = new Button("Kosongkan Form");
        gayaTombolGaris(btnBersih, HIJAU);

        HBox barisTombol = new HBox(
                10, btnTambah, btnUbah, btnHapus, btnBersih);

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

        // Event tombol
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

        btnMaps.setOnAction(e -> {
            if (terpilih != null) {
                getHostServices().showDocument(
                        terpilih.getLinkMaps());
            }
        });

        listLokasi.setOnMouseClicked(e -> {
            int idx = listLokasi.getSelectionModel()
                    .getSelectedIndex();

            if (tampil != null && idx >= 0 && idx < tampil.length) {
                tampilDetail(tampil[idx]);
            }
        });

        // Layout utama
        VBox root = new VBox(16, header, kolom, kartuForm);
        root.setPadding(new Insets(20));
        root.setStyle(
                "-fx-background-color: " + LATAR
                + "; -fx-font-family: 'Segoe UI', Arial;");

        ScrollPane gulir = new ScrollPane(root);
        gulir.setFitToWidth(true);
        gulir.setStyle(
                "-fx-background: " + LATAR
                + "; -fx-background-color: " + LATAR + ";");

        refreshDaftar();

        Scene scene = new Scene(gulir, 960, 740);
        stage.setTitle("TitikDaya");
        stage.setScene(scene);
        stage.show();
    }

    // Mengatur tampilan kartu
    private void gayaKartu(VBox kartu) {
        kartu.setPadding(new Insets(16));
        kartu.setStyle(
                "-fx-background-color: white; -fx-background-radius: 26;"
                + " -fx-effect: dropshadow(gaussian, "
                + "rgba(11,37,69,0.20), 14, 0, 0, 3);");
    }

    // Mengatur tampilan tombol
    private void gayaTombol(
            Button tombol, String warna, String warnaHover) {

        String dasar =
                "-fx-background-radius: 24; "
                + "-fx-font-weight: bold; -fx-font-size: 13px;"
                + " -fx-padding: 8 22 8 22; "
                + "-fx-cursor: hand; -fx-text-fill: white;";

        String normal = dasar
                + " -fx-background-color: " + warna + ";";

        String hover = dasar
                + " -fx-background-color: " + warnaHover + ";";

        tombol.setStyle(normal);
        tombol.setOnMouseEntered(e -> tombol.setStyle(hover));
        tombol.setOnMouseExited(e -> tombol.setStyle(normal));
    }

    // Mengatur tombol dengan garis tepi
    private void gayaTombolGaris(Button tombol, String warna) {
        String dasar =
                "-fx-background-radius: 24; -fx-border-radius: 24;"
                + " -fx-border-width: 2; -fx-border-color: " + warna + ";"
                + " -fx-font-weight: bold; -fx-font-size: 13px;"
                + " -fx-padding: 6 20 6 20; -fx-cursor: hand;";

        String normal = dasar
                + " -fx-background-color: white; -fx-text-fill: "
                + warna + ";";

        String hover = dasar
                + " -fx-background-color: " + warna
                + "; -fx-text-fill: white;";

        tombol.setStyle(normal);
        tombol.setOnMouseEntered(e -> tombol.setStyle(hover));
        tombol.setOnMouseExited(e -> tombol.setStyle(normal));
    }

    // Mengatur tampilan kolom input
    private void gayaIsian(TextField field) {
        field.setStyle(
                "-fx-background-color: white; -fx-background-radius: 22;"
                + " -fx-border-color: #B7D8C4; -fx-border-radius: 22;"
                + " -fx-border-width: 1.5;"
                + " -fx-padding: 7 16 7 16; -fx-font-size: 13px;"
                + " -fx-text-fill: " + BIRU_TUA + ";");
    }

    private void gayaJudulBagian(Label label) {
        label.setStyle(
                "-fx-font-size: 14px; -fx-font-weight: bold; "
                + "-fx-text-fill: " + BIRU_TUA + ";");
    }

    private Label labelForm(String teks) {
        Label label = new Label(teks);
        gayaJudulBagian(label);
        return label;
    }

    // Proses pencarian
    private void aksiCari() {
        String kunci = tfCari.getText().trim();

        if (kunci.isEmpty()) {
            tampilAlert(AlertType.WARNING, "Peringatan",
                    "Kolom pencarian belum diisi. "
                    + "Ketik nama lokasi atau kecamatan.");
            return;
        }

        filterAktif = kunci;
        refreshDaftar();

        if (tampil.length == 0) {
            tampilAlert(AlertType.INFORMATION, "Hasil Pencarian",
                    "Data tidak tersedia untuk kata kunci \""
                    + kunci + "\".");
        }
    }

    // Menampilkan detail berdasarkan nomor
    private void aksiDetail() {
        String teks = tfNomor.getText().trim();

        if (teks.isEmpty()) {
            tampilAlert(AlertType.WARNING, "Peringatan",
                    "Kolom nomor lokasi belum diisi.");
            return;
        }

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

    // Menambahkan lokasi melalui Controller
    private void aksiTambah() {
        String nama = tfNama.getText();
        String alamat = tfAlamat.getText();
        String kecamatan = tfKecamatan.getText();
        String fasilitas = tfFasilitas.getText();

        String pesan = controller.tambah(
                nama, alamat, kecamatan, fasilitas);

        if (pesan != null) {
            tampilAlert(AlertType.WARNING, "Peringatan", pesan);
            return;
        }

        tfCari.clear();
        filterAktif = "";
        refreshDaftar();
        bersihkanForm();

        tampilAlert(AlertType.INFORMATION, "Berhasil",
                "Lokasi berhasil ditambahkan.");
    }

    // Mengubah lokasi melalui Controller
    private void aksiUbah() {
        if (terpilih == null) {
            tampilAlert(AlertType.WARNING, "Peringatan",
                    "Pilih dulu lokasi yang ingin diubah dari daftar.");
            return;
        }

        String pesan = controller.ubah(
                terpilih,
                tfNama.getText(),
                tfAlamat.getText(),
                tfKecamatan.getText(),
                tfFasilitas.getText()
        );

        if (pesan != null) {
            tampilAlert(AlertType.WARNING, "Peringatan", pesan);
            return;
        }

        refreshDaftar();
        tampilDetail(terpilih);

        tampilAlert(AlertType.INFORMATION, "Berhasil",
                "Data lokasi berhasil diubah.");
    }

    // Menghapus lokasi melalui Controller
    private void aksiHapus() {
        if (terpilih == null) {
            tampilAlert(AlertType.WARNING, "Peringatan",
                    "Pilih dulu lokasi yang ingin dihapus dari daftar.");
            return;
        }

        Alert konfirmasi = new Alert(AlertType.CONFIRMATION);
        konfirmasi.setTitle("Konfirmasi Hapus");
        konfirmasi.setHeaderText(null);
        konfirmasi.setContentText(
                "Yakin ingin menghapus \"" + terpilih.getNama() + "\"?");

        Optional<ButtonType> jawaban = konfirmasi.showAndWait();

        if (jawaban.isPresent()
                && jawaban.get() == ButtonType.OK) {

            String namaDihapus = terpilih.getNama();

            if (controller.hapus(terpilih)) {
                bersihkanForm();
                refreshDaftar();

                tampilAlert(AlertType.INFORMATION, "Berhasil",
                        "Lokasi \"" + namaDihapus
                        + "\" berhasil dihapus.");
            } else {
                tampilAlert(AlertType.ERROR, "Gagal",
                        "Lokasi tidak ditemukan.");
            }
        }
    }

    // Memuat daftar lokasi sesuai pencarian
    private void refreshDaftar() {
        if (filterAktif.isEmpty()) {
            tampilkanDaftar(controller.getSemua());
        } else {
            tampilkanDaftar(controller.cari(filterAktif));
        }
    }

    // Menampilkan data pada ListView
    private void tampilkanDaftar(SPKLU[] daftar) {
        tampil = daftar;
        listLokasi.getItems().clear();

        for (int i = 0; i < daftar.length; i++) {
            listLokasi.getItems().add(
                    (i + 1) + ". " + daftar[i].getNama()
                    + " (" + daftar[i].getKecamatan() + ")");
        }

        lblStatus.setText(
                "Menampilkan " + daftar.length + " lokasi");
    }

    // Menampilkan detail lokasi terpilih
    private void tampilDetail(SPKLU lokasi) {
        terpilih = lokasi;

        areaDetail.setText(
                "Nama      : " + lokasi.getNama()
                + "\nAlamat    : " + lokasi.getAlamat()
                + "\nKecamatan : " + lokasi.getKecamatan()
                + "\nFasilitas : " + lokasi.getFasilitas()
                + "\n\nGoogle Maps:\n" + lokasi.getLinkMaps());

        btnMaps.setDisable(false);

        tfNama.setText(lokasi.getNama());
        tfAlamat.setText(lokasi.getAlamat());
        tfKecamatan.setText(lokasi.getKecamatan());

        if (lokasi.getFasilitas().equals("-")) {
            tfFasilitas.clear();
        } else {
            tfFasilitas.setText(lokasi.getFasilitas());
        }
    }

    // Mengosongkan form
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

    // Menampilkan pesan kepada pengguna
    private void tampilAlert(
            AlertType tipe, String judul, String pesan) {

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

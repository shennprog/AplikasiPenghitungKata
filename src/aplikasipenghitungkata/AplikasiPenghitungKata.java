package aplikasipenghitungkata;

import java.awt.*;
import java.awt.event.*;
import java.io.*;
import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

public class AplikasiPenghitungKata extends JFrame {

    private JTextArea txtAreaInput;
    private JLabel lblKata, lblKarakter, lblKalimat, lblParagraf, lblHasilCari;
    private JButton btnCari, btnHitung, btnSimpan;
    private JTextField txtCari;

    public AplikasiPenghitungKata() {
        setTitle("Aplikasi Penghitung Kata");
        setSize(550, 650);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10,10));

        // TEXT AREA
        txtAreaInput = new JTextArea();
        txtAreaInput.setLineWrap(true);
        txtAreaInput.setWrapStyleWord(true);
        JScrollPane scrollPane = new JScrollPane(txtAreaInput);
        add(scrollPane, BorderLayout.CENTER);

        // PANEL PENCARIAN
        JPanel panelCari = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelCari.add(new JLabel("Cari Kata: "));
        txtCari = new JTextField(20);
        panelCari.add(txtCari);
        btnCari = new JButton("Cari Kata");
        panelCari.add(btnCari);

        lblHasilCari = new JLabel(" ");
        panelCari.add(lblHasilCari);

        add(panelCari, BorderLayout.NORTH);

        // PANEL INFORMASI
        JPanel panelInfo = new JPanel(new GridLayout(4, 2, 5, 5));
        panelInfo.add(new JLabel("Jumlah Kata :"));
        lblKata = new JLabel("0");
        panelInfo.add(lblKata);

        panelInfo.add(new JLabel("Jumlah Karakter :"));
        lblKarakter = new JLabel("0");
        panelInfo.add(lblKarakter);

        panelInfo.add(new JLabel("Jumlah Kalimat :"));
        lblKalimat = new JLabel("0");
        panelInfo.add(lblKalimat);

        panelInfo.add(new JLabel("Jumlah Paragraf :"));
        lblParagraf = new JLabel("0");
        panelInfo.add(lblParagraf);

        // PANEL TOMBOL
        JPanel panelButton = new JPanel(new FlowLayout());
        btnHitung = new JButton("Hitung Manual");
        btnSimpan = new JButton("Simpan ke File");
        panelButton.add(btnHitung);
        panelButton.add(btnSimpan);

        JPanel southPanel = new JPanel(new BorderLayout());
        southPanel.add(panelInfo, BorderLayout.CENTER);
        southPanel.add(panelButton, BorderLayout.SOUTH);

        add(southPanel, BorderLayout.SOUTH);

        // EVENT LISTENER
        txtAreaInput.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { hitungSemua(); }
            public void removeUpdate(DocumentEvent e) { hitungSemua(); }
            public void changedUpdate(DocumentEvent e) { hitungSemua(); }
        });

        btnHitung.addActionListener(e -> hitungSemua());
        btnCari.addActionListener(e -> cariKata());
        btnSimpan.addActionListener(e -> simpanKeFile());

    }

    private void hitungSemua() {
        String text = txtAreaInput.getText().trim();

        int karakter = text.length();
        int kata = text.isEmpty() ? 0 : text.split("\\s+").length;
        int kalimat = text.isEmpty() ? 0 : text.split("[.!?]+").length;
        int paragraf = text.isEmpty() ? 0 : text.split("\\n+").length;

        lblKarakter.setText(String.valueOf(karakter));
        lblKata.setText(String.valueOf(kata));
        lblKalimat.setText(String.valueOf(kalimat));
        lblParagraf.setText(String.valueOf(paragraf));
    }

    private void cariKata() {
        String cari = txtCari.getText().trim().toLowerCase();
        String text = txtAreaInput.getText().toLowerCase();

        if (cari.isEmpty()) {
            lblHasilCari.setText("Masukkan kata!");
            return;
        }

        int count = 0;
        for (String k : text.split("\\s+")) {
            if (k.equals(cari)) count++;
        }

        lblHasilCari.setText("Kata '" + cari + "' ditemukan: " + count + " kali");
    }

    private void simpanKeFile() {
        JFileChooser chooser = new JFileChooser();
        if (chooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            try {
                File file = chooser.getSelectedFile();
                BufferedWriter bw = new BufferedWriter(new FileWriter(file));

                bw.write("=== HASIL PERHITUNGAN ===\n");
                bw.write("Teks:\n" + txtAreaInput.getText() + "\n\n");
                bw.write("Jumlah Kata: " + lblKata.getText() + "\n");
                bw.write("Jumlah Karakter: " + lblKarakter.getText() + "\n");
                bw.write("Jumlah Kalimat: " + lblKalimat.getText() + "\n");
                bw.write("Jumlah Paragraf: " + lblParagraf.getText() + "\n");
                bw.close();

                JOptionPane.showMessageDialog(this, "Berhasil disimpan!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Gagal menyimpan!");
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AplikasiPenghitungKata().setVisible(true));
    }
}

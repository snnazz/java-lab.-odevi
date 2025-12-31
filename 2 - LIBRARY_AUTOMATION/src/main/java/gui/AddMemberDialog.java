package gui;

import model.Members;
import service.MemberManager;
import javax.swing.*;
import java.awt.*;

public class AddMemberDialog extends JDialog {
    // ID alanını kaldırdık çünkü artık otomatik atanıyor
    private JTextField txtName = new JTextField(15);
    private JTextField txtLastName = new JTextField(15);
    private JTextField txtPhone = new JTextField(15);
    private JTextField txtEmail = new JTextField(15);
    private JButton btnSave = new JButton("Üye Kaydet");
    private boolean isSucceeded = false;

    public AddMemberDialog(JFrame parent, MemberManager memberManager) {
        // 1. Modal Pencere Ayarı (Arka planı kilitler)
        super(parent, "Yeni Üye Kaydı", true);

        // 2. Bileşenleri Başlatma (NullPointerException önlemi)
        txtName = new JTextField();
        txtLastName = new JTextField();
        txtPhone = new JTextField();
        txtEmail = new JTextField();
        btnSave = new JButton("Kaydet");
        JButton btnCancel = new JButton("Vazgeç"); // Yeni eklenen buton

        // 3. Tasarım: 5 satır, 2 sütun
        JPanel contentPanel = new JPanel(new GridLayout(5, 2, 10, 15));
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        contentPanel.add(new JLabel("İsim:"));
        contentPanel.add(txtName);

        contentPanel.add(new JLabel("Soyisim:"));
        contentPanel.add(txtLastName);

        contentPanel.add(new JLabel("Telefon:"));
        contentPanel.add(txtPhone);

        contentPanel.add(new JLabel("E-Mail:"));
        contentPanel.add(txtEmail);

        // Sol tarafa Vazgeç, Sağ tarafa Kaydet
        contentPanel.add(btnCancel);
        contentPanel.add(btnSave);

        add(contentPanel);

        // --- BUTON TASARIMLARI ---

        // Kaydet (Yeşil)
        btnSave.setBackground(new Color(34, 139, 34));
        btnSave.setForeground(Color.WHITE);
        btnSave.setFocusPainted(false);
        btnSave.setBorderPainted(false);
        btnSave.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnSave.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Vazgeç (Kırmızı/Gri)
        btnCancel.setBackground(new Color(220, 20, 60));
        btnCancel.setForeground(Color.WHITE);
        btnCancel.setFocusPainted(false);
        btnCancel.setBorderPainted(false);
        btnCancel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnCancel.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // --- AKSİYONLAR ---

        // Vazgeç Butonu: Pencereyi kapatır
        btnCancel.addActionListener(e -> dispose());

        // Kaydet Butonu
        btnSave.addActionListener(e -> {
            try {
                String name = txtName.getText().trim();
                String lastName = txtLastName.getText().trim();
                String phone = txtPhone.getText().trim();
                String email = txtEmail.getText().trim();

                // Boş Alan Kontrolü
                if (name.isEmpty() || lastName.isEmpty() || phone.isEmpty() || email.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Lütfen tüm alanları doldurun!", "Eksik Bilgi", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                // Members nesnesi oluşturma (ID 0 verilir, DB atar)
                Members member = new Members(0, name, lastName, phone);
                member.setEmail(email);

                // MemberManager'a ekleme
                memberManager.addMember(member);

                // Başarılı işlem bayrağı
                isSucceeded = true;

                JOptionPane.showMessageDialog(this, "Yeni üye başarıyla kaydedildi.", "İşlem Başarılı", JOptionPane.INFORMATION_MESSAGE);
                dispose();

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Kayıt hatası: " + ex.getMessage(), "Sistem Hatası", JOptionPane.ERROR_MESSAGE);
            }
        });

        setResizable(false);
        pack();
        setLocationRelativeTo(parent);
    }

    public boolean isSucceeded() {
        return isSucceeded;
    }
}
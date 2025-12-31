package model; // Paket yapısını ana dizine göre güncelledik

import gui.RoleSelectionFrame;
import javax.swing.*;
import java.awt.*;

public class Main {
    public static void main(String[] args) {
        // 1. İşletim sistemi teması ayarları
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());

            // Alternatif: Daha modern bir görünüm için font iyileştirmesi
            UIManager.put("Label.font", new Font("Segoe UI", Font.PLAIN, 14));
            UIManager.put("Button.font", new Font("Segoe UI", Font.BOLD, 13));
        } catch (Exception e) {
            e.printStackTrace();
        }

        // 2. Uygulamanın başlatılması
        SwingUtilities.invokeLater(() -> {
            try {
                // Rol seçim ekranını başlat
                RoleSelectionFrame loginFrame = new RoleSelectionFrame();
                loginFrame.setVisible(true);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null,
                        "Uygulama başlatılırken bir hata oluştu: " + e.getMessage(),
                        "Kritik Hata",
                        JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}
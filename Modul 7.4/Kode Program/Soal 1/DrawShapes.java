// Nama  : Muhammad Davian Melvin
// Kelas : XI PPLG 1
// Modul : 7.4 - Soal 1

import java.awt.*;
import javax.swing.*;

// Versi grayscale (hitam, putih, abu-abu) dari program DrawShapes.
// Catatan: java.applet.Applet sudah dihapus dari JDK versi terbaru, sehingga program ini
// memakai JPanel + JFrame (Swing) agar dapat dijalankan di semua versi Java.
// Struktur kode (init, paint, warna, font, bentuk) dibuat sama dengan aslinya.
public final class DrawShapes extends JPanel {
    private static final long serialVersionUID = 1L;
    Font font;
    Color blackColor;      // pengganti redColor
    Color darkGrayColor;   // pengganti blueColor
    Color whiteColor;      // pengganti Color.CYAN
    Color backgroundColor; // pengganti Color.orange

    public DrawShapes() {
        init();
    }

    private void init() {
        font = new Font("Arial", Font.ITALIC, 18);
        blackColor = Color.BLACK;               // dulu merah
        backgroundColor = Color.LIGHT_GRAY;     // dulu oranye
        darkGrayColor = new Color(60, 60, 60);  // dulu biru (0,0,122)
        whiteColor = Color.WHITE;               // dulu cyan
        setBackground(backgroundColor);
        setPreferredSize(new Dimension(300, 300));
    }

    @Override
    protected void paintComponent(Graphics graph) {
        super.paintComponent(graph);
        graph.setFont(font);
        graph.setColor(Color.BLACK);
        graph.drawString("Draw Shapes", 90, 20);
        graph.setColor(darkGrayColor);
        graph.drawRect(120, 120, 120, 120);
        graph.fillRect(115, 115, 90, 90);
        graph.setColor(blackColor);
        graph.fillArc(110, 110, 50, 50, 0, 360);
        graph.setColor(whiteColor);
        graph.drawRect(50, 50, 50, 50);
        graph.fillRect(50, 50, 60, 60);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Draw Shapes - Grayscale");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new DrawShapes());
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}

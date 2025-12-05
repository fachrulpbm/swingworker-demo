import javax.swing.*;

import net.miginfocom.swing.MigLayout;

import java.awt.*;


public class Demo1 extends JFrame {

    private JButton btnStart;
    private JLabel lblStatus;
    private JTextArea txtResult;    

    public Demo1() {
        setTitle("Demo 1: Thread Biasa");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 450);
        setLocationRelativeTo(null);

        // MiGLayout
        setLayout(new MigLayout("fill, debug, insets 20", "[grow]", "[][grow][]"));

        btnStart = new JButton("Mulai Tugas Berat di Thread Biasa");
        btnStart.setFont(new Font("Segoe UI", Font.BOLD, 18));
        btnStart.setPreferredSize(new Dimension(0, 55));

        lblStatus = new JLabel("Status: Siap", JLabel.CENTER);
        lblStatus.setFont(new Font("Segoe UI", Font.PLAIN, 22));
        lblStatus.setForeground(new Color(180, 0, 0));

        txtResult = new JTextArea();
        txtResult.setEditable(false);
        txtResult.setFont(new Font("Consolas", Font.PLAIN, 15));
        JScrollPane scroll = new JScrollPane(txtResult);

        add(btnStart, "h 20%, w 100%, wrap");
        add(lblStatus, "h 20%, w 100%, wrap");
        add(scroll, "h 60%, w 100%");

        btnStart.addActionListener(e -> {
            btnStart.setEnabled(false);
            lblStatus.setText("Status: Sedang bekerja di background thread...");
            txtResult.setText("");

            new Thread(() -> {
                for (int i = 10; i >= 0; i--) {
                    final int sec = i;

                    txtResult.append("Hitung mundur: " + sec + " detik\n");
                    txtResult.setCaretPosition(txtResult.getDocument().getLength());
                    lblStatus.setText("Sisa " + sec + " detik (dari background thread)");

                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException ex) {
                        Thread.currentThread().interrupt();
                    }
                }

                lblStatus.setText("Selesai!");
                JOptionPane.showMessageDialog(null, 
                    "Proses selesai! (tapi ini juga salah thread)", 
                    "Selesai", JOptionPane.INFORMATION_MESSAGE);

            }).start();

            lblStatus.setText(lblStatus.getText() + " → UI masih bisa digerakkan!");
            btnStart.setEnabled(true);
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {}
            
            new Demo2().setVisible(true);
        });
    }
}
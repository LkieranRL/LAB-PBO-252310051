
package com.ibik.pbo.Pembelajaran;

import java.awt.EventQueue;
import java.awt.FlowLayout;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.border.EmptyBorder;

public class Latihan01 extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;

    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    Latihan01 frame = new Latihan01();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /**
     * Create the frame.
     */
    public Latihan01() {
        setTitle("Latihan 01");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 450, 180);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JButton btnHello = new JButton("ハロー");
        btnHello.setBounds(96, 26, 102, 41);
        contentPane.add(btnHello);
        
                JButton btnIBIK = new JButton("IBIK");
                btnIBIK.setBounds(169, 90, 102, 41);
                contentPane.add(btnIBIK);
                
                        btnIBIK.addActionListener(e -> {
                            JOptionPane.showMessageDialog(
                                this,
                                "IBIK is an acronym for 'Institute Bisnis dan Informatika Kesatuan'",
                                "You just click IBIK",
                                JOptionPane.INFORMATION_MESSAGE
                            );
                        });

        JButton btnEveryone = new JButton("ทุกคน");
        btnEveryone.setBounds(251, 27, 102, 41);
        contentPane.add(btnEveryone);

        btnHello.addActionListener(e -> {
            JOptionPane.showMessageDialog(
                this,
                "ハロー is a word for 'Hello'",
                "You just click ハロー",
                JOptionPane.INFORMATION_MESSAGE
            );
        });

        btnEveryone.addActionListener(e -> {
            JOptionPane.showMessageDialog(
                this,
                "ทุกคน is a word for 'Everyone'",
                "You just click ทุกคน",
                JOptionPane.INFORMATION_MESSAGE
            );
        });

    }

}

package com.ibik.pbo.Pembelajaran;

import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;
import javax.swing.*;

public class KeyListenerDemo extends JFrame implements KeyListener {

    private GamePanel gamePanel;

    private int x = 180;
    private int y = 120;

    private final int slimeSize = 65;
    private final int speed = 15;

    private boolean touchingEdge = false;

    public KeyListenerDemo() {
        setTitle("KeyListener - Slime Movement");
        setSize(600, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel lblInfo = new JLabel(
            "Gunakan W A S D atau tombol panah untuk menggerakkan slime",
            SwingConstants.CENTER
        );

        lblInfo.setFont(new Font("Arial", Font.BOLD, 14));
        lblInfo.setBorder(BorderFactory.createEmptyBorder(12, 5, 12, 5));

        add(lblInfo, BorderLayout.NORTH);

        gamePanel = new GamePanel();
        gamePanel.setFocusable(true);
        gamePanel.addKeyListener(this);

        add(gamePanel, BorderLayout.CENTER);

        setVisible(true);
        gamePanel.requestFocusInWindow();
    }

    private void moveSlime(int key) {
        switch (key) {
            case KeyEvent.VK_W:
            case KeyEvent.VK_UP:
                y -= speed;
                break;

            case KeyEvent.VK_S:
            case KeyEvent.VK_DOWN:
                y += speed;
                break;

            case KeyEvent.VK_A:
            case KeyEvent.VK_LEFT:
                x -= speed;
                break;

            case KeyEvent.VK_D:
            case KeyEvent.VK_RIGHT:
                x += speed;
                break;

            default:
                return;
        }

        int maxX = gamePanel.getWidth() - slimeSize;
        int maxY = gamePanel.getHeight() - slimeSize;

        boolean hitEdge = false;

        if (x < 0) {
            x = 0;
            hitEdge = true;
        }

        if (y < 0) {
            y = 0;
            hitEdge = true;
        }

        if (x > maxX) {
            x = maxX;
            hitEdge = true;
        }

        if (y > maxY) {
            y = maxY;
            hitEdge = true;
        }

        touchingEdge = hitEdge;

        gamePanel.repaint();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        moveSlime(e.getKeyCode());
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    private class GamePanel extends JPanel {

        public GamePanel() {
            setBackground(Color.WHITE);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
            );

            drawSlime(g2);

            g2.dispose();
        }

        private void drawSlime(Graphics2D g2) {

            Color slimeColor = touchingEdge
                ? new Color(239, 75, 75)
                : new Color(65, 160, 245);

            Color darkColor = touchingEdge
                ? new Color(190, 45, 65)
                : new Color(35, 105, 205);

            g2.setColor(new Color(0, 0, 0, 35));
            g2.fillOval(x + 8, y + 53, 50, 12);

            Path2D body = new Path2D.Double();

            body.moveTo(x + 5, y + 48);
            body.curveTo(
                x - 2, y + 35,
                x + 8, y + 15,
                x + 23, y + 8
            );

            body.curveTo(
                x + 35, y - 1,
                x + 55, y + 10,
                x + 60, y + 28
            );

            body.curveTo(
                x + 68, y + 42,
                x + 57, y + 56,
                x + 43, y + 59
            );

            body.curveTo(
                x + 27, y + 66,
                x + 9, y + 60,
                x + 5, y + 48
            );

            body.closePath();

            GradientPaint gradient = new GradientPaint(
                x, y, slimeColor.brighter(),
                x + 40, y + 65, darkColor
            );

            g2.setPaint(gradient);
            g2.fill(body);

            g2.setColor(darkColor);
            g2.setStroke(new BasicStroke(2));
            g2.draw(body);

            g2.setColor(new Color(255, 255, 255, 120));
            g2.fillOval(x + 15, y + 13, 13, 7);

            g2.setColor(Color.WHITE);
            g2.fillOval(x + 17, y + 27, 11, 15);
            g2.fillOval(x + 39, y + 27, 11, 15);

            g2.setColor(new Color(35, 35, 55));
            g2.fillOval(x + 20, y + 32, 6, 9);
            g2.fillOval(x + 42, y + 32, 6, 9);

            g2.setColor(Color.WHITE);
            g2.fillOval(x + 21, y + 33, 3, 3);
            g2.fillOval(x + 43, y + 33, 3, 3);

            g2.setColor(new Color(255, 170, 180, 180));
            g2.fillOval(x + 8, y + 43, 12, 6);
            g2.fillOval(x + 48, y + 43, 12, 6);

            g2.setColor(new Color(65, 35, 45));
            g2.setStroke(new BasicStroke(
                2,
                BasicStroke.CAP_ROUND,
                BasicStroke.JOIN_ROUND
            ));

            g2.drawArc(x + 27, y + 42, 12, 8, 200, 140);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new KeyListenerDemo();
        });
    }
}
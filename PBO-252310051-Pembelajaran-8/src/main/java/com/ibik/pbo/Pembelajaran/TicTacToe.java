package com.ibik.pbo.Pembelajaran;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class TicTacToe extends JFrame implements MouseListener {

    private JButton[][] buttons = new JButton[3][3];
    private JLabel lblTurn;
    private JLabel lblScore;
    private char currentPlayer = 'X';
    private int scoreX = 0;
    private int scoreO = 0;
    private int moves = 0;
    private boolean gameOver = false;

    public TicTacToe() {
        setTitle("Tic Tac Toe");
        setSize(450, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel topPanel = new JPanel(new GridLayout(2, 1, 5, 5));

        lblTurn = new JLabel("Giliran Pemain: X", SwingConstants.CENTER);
        lblTurn.setFont(new Font("Arial", Font.BOLD, 22));

        lblScore = new JLabel("Skor X: 0 | Skor O: 0", SwingConstants.CENTER);
        lblScore.setFont(new Font("Arial", Font.PLAIN, 18));

        topPanel.add(lblTurn);
        topPanel.add(lblScore);

        add(topPanel, BorderLayout.NORTH);

        JPanel boardPanel = new JPanel(new GridLayout(3, 3, 5, 5));
        boardPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                buttons[row][col] = new JButton("");
                buttons[row][col].setFont(new Font("Arial", Font.BOLD, 50));
                buttons[row][col].setFocusPainted(false);
                buttons[row][col].addMouseListener(this);
                buttons[row][col].putClientProperty("row", row);
                buttons[row][col].putClientProperty("col", col);

                boardPanel.add(buttons[row][col]);
            }
        }

        add(boardPanel, BorderLayout.CENTER);

        JButton btnRestart = new JButton("Main Lagi");
        btnRestart.setFont(new Font("Arial", Font.BOLD, 16));
        btnRestart.addActionListener(e -> resetGame());

        JPanel bottomPanel = new JPanel();
        bottomPanel.add(btnRestart);

        add(bottomPanel, BorderLayout.SOUTH);
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        if (gameOver) {
            return;
        }

        JButton clickedButton = (JButton) e.getSource();

        if (!clickedButton.getText().isEmpty()) {
            return;
        }

        clickedButton.setText(String.valueOf(currentPlayer));

        if (currentPlayer == 'X') {
            clickedButton.setForeground(Color.BLUE);
        } else {
            clickedButton.setForeground(Color.RED);
        }

        moves++;

        if (checkWinner()) {
            gameOver = true;

            if (currentPlayer == 'X') {
                scoreX++;
                JOptionPane.showMessageDialog(this, "Pemain X Menang!");
            } else {
                scoreO++;
                JOptionPane.showMessageDialog(this, "Pemain O Menang!");
            }

            updateScore();
            lblTurn.setText("Permainan Selesai");
            return;
        }

        if (moves == 9) {
            gameOver = true;
            JOptionPane.showMessageDialog(this, "Permainan Seri!");
            lblTurn.setText("Permainan Selesai");
            return;
        }

        currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
        lblTurn.setText("Giliran Pemain: " + currentPlayer);
    }

    private boolean checkWinner() {
        for (int i = 0; i < 3; i++) {
            if (buttons[i][0].getText().equals(String.valueOf(currentPlayer)) &&
                buttons[i][1].getText().equals(String.valueOf(currentPlayer)) &&
                buttons[i][2].getText().equals(String.valueOf(currentPlayer))) {
                return true;
            }

            if (buttons[0][i].getText().equals(String.valueOf(currentPlayer)) &&
                buttons[1][i].getText().equals(String.valueOf(currentPlayer)) &&
                buttons[2][i].getText().equals(String.valueOf(currentPlayer))) {
                return true;
            }
        }

        if (buttons[0][0].getText().equals(String.valueOf(currentPlayer)) &&
            buttons[1][1].getText().equals(String.valueOf(currentPlayer)) &&
            buttons[2][2].getText().equals(String.valueOf(currentPlayer))) {
            return true;
        }

        if (buttons[0][2].getText().equals(String.valueOf(currentPlayer)) &&
            buttons[1][1].getText().equals(String.valueOf(currentPlayer)) &&
            buttons[2][0].getText().equals(String.valueOf(currentPlayer))) {
            return true;
        }

        return false;
    }

    private void updateScore() {
        lblScore.setText("Skor X: " + scoreX + " | Skor O: " + scoreO);
    }

    private void resetGame() {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                buttons[row][col].setText("");
            }
        }

        currentPlayer = 'X';
        moves = 0;
        gameOver = false;
        lblTurn.setText("Giliran Pemain: X");
    }

    @Override
    public void mousePressed(MouseEvent e) {
    }

    @Override
    public void mouseReleased(MouseEvent e) {
    }

    @Override
    public void mouseEntered(MouseEvent e) {
    }

    @Override
    public void mouseExited(MouseEvent e) {
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new TicTacToe().setVisible(true);
        });
    }
}
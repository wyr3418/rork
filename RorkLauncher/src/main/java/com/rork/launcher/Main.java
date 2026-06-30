package com.rork.launcher;

import com.formdev.flatlaf.FlatDarkLaf;
import com.rork.launcher.launch.GameLauncher;

import javax.swing.*;
import java.awt.*;
import java.io.FileWriter;
import java.io.IOException;

public class Main {

    public static void main(String[] args) {
        // Applique le thème sombre moderne
        try {
            UIManager.setLookAndFeel(new FlatDarkLaf());
        } catch (Exception ex) {
            System.err.println("Erreur du thème.");
        }

        SwingUtilities.invokeLater(() -> afficherFenetre());
    }

    private static void afficherFenetre() {
        JFrame frame = new JFrame("Rork Launcher - Spiral Knights");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 350);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout(10, 10));

        JLabel titre = new JLabel("Paramètres d'Optimisation", SwingConstants.CENTER);
        titre.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titre.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        frame.add(titre, BorderLayout.NORTH);

        JPanel panelOptions = new JPanel(new GridLayout(3, 2, 10, 20));
        panelOptions.setBorder(BorderFactory.createEmptyBorder(10, 40, 10, 40));

        panelOptions.add(new JLabel("Mémoire RAM :"));
        JComboBox<String> comboRam = new JComboBox<>(new String[]{"2G", "4G", "6G", "8G"});
        comboRam.setSelectedItem("4G");
        panelOptions.add(comboRam);

        panelOptions.add(new JLabel("Plateforme :"));
        JComboBox<String> comboPlateforme = new JComboBox<>(new String[]{"Standalone", "Steam"});
        panelOptions.add(comboPlateforme);

        frame.add(panelOptions, BorderLayout.CENTER);

        JPanel panelBas = new JPanel();
        panelBas.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        
        JButton btnJouer = new JButton("LANCER LE JEU");
        btnJouer.setFont(new Font("Segoe UI", Font.BOLD, 18));
        btnJouer.setBackground(new Color(41, 128, 185));
        btnJouer.setForeground(Color.WHITE);
        btnJouer.setFocusPainted(false);
        btnJouer.setPreferredSize(new Dimension(250, 50));
        
        btnJouer.addActionListener(e -> {
            btnJouer.setEnabled(false);
            btnJouer.setText("LANCEMENT...");

            // 1. Génération du fichier tweaks.yml
            genererTweaksYml();

            // 2. Lancement du jeu
            String ram = (String) comboRam.getSelectedItem();
            String plateforme = (String) comboPlateforme.getSelectedItem();
            GameLauncher.lancerJeu(ram, plateforme, frame);
        });

        panelBas.add(btnJouer);
        frame.add(panelBas, BorderLayout.SOUTH);

        frame.setVisible(true);
    }

    // Méthode qui crée ton fichier de tweaks au même endroit que le launcher
    private static void genererTweaksYml() {
        try (FileWriter writer = new FileWriter("tweaks.yml")) {
            writer.write("interpolation: 3\n");
            writer.write("inputbuffer: 1\n");
            System.out.println("Fichier tweaks.yml généré avec succès.");
        } catch (IOException e) {
            System.out.println("Erreur lors de la création de tweaks.yml : " + e.getMessage());
        }
    }
}
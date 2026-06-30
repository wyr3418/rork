package com.rork.launcher.launch;

import javax.swing.*;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class GameLauncher {

    public static void lancerJeu(String ram, String plateforme, JFrame fenetreParent) {
        try {
            // --- MODE STEAM ---
            if (plateforme.equals("Steam")) {
                System.out.println("Lancement via Steam...");
                new ProcessBuilder("cmd", "/c", "start", "steam://rungameid/99900").start();
                System.exit(0);
                return;
            }

            // --- MODE STANDALONE (Le vrai Bypass) ---
            System.out.println("Préparation du lancement Standalone...");

            String cheminDossierJeu = System.getProperty("user.dir");
            File dossierJeu = new File(cheminDossierJeu);

            // Le Classpath (charge code/ ET les mods comme core.jar)
            String sep = System.getProperty("os.name").toLowerCase().contains("win") ? ";" : ":";
            String classpath = cheminDossierJeu + "/code/*" + sep + cheminDossierJeu + "/*";

            List<String> commande = new ArrayList<>();
            commande.add("java"); // Utilise Java 8 (ou 21 si tu as mis à jour)

            // RAM
            commande.add("-Xmx" + ram);
            commande.add("-Xms" + ram);

            // Optimisations
            commande.add("-XX:+UseG1GC");
            commande.add("-XX:+DisableExplicitGC");

            // Variables vitales de Spiral Knights
            commande.add("-Dappdir=" + cheminDossierJeu);
            commande.add("-Dresource_dir=" + cheminDossierJeu + "/rsrc");
            commande.add("-Dcom.threerings.io.enumPolicy=ORDINAL");
            commande.add("-Dcom.threerings.getdown=false");
            commande.add("-Dsun.java2d.noddraw=true");
            commande.add("-Djava.library.path=" + cheminDossierJeu + "/native");

            commande.add("-cp");
            commande.add(classpath);

            // Classe principale
            commande.add("com.threerings.projectx.client.ProjectXApp");
            
            // Argument de sécurité
            commande.add("one-click");

            ProcessBuilder pb = new ProcessBuilder(commande);
            pb.directory(dossierJeu);
            pb.inheritIO();
            pb.start();

            System.exit(0);

        } catch (IOException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(fenetreParent, "Erreur de lancement : " + e.getMessage());
        }
    }
}
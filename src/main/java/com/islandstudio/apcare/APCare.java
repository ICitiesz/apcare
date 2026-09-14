package com.islandstudio.apcare;

import com.formdev.flatlaf.themes.FlatMacDarkLaf;
import com.islandstudio.apcare.constant.io.PersistenceFile;
import com.islandstudio.apcare.constant.view.FontManager;
import com.islandstudio.apcare.constant.view.PanelView;
import com.islandstudio.apcare.core.AppContext;
import com.islandstudio.apcare.presentation.MainFrame;

import javax.swing.*;
import java.awt.*;
import java.util.logging.LogManager;
import java.util.logging.Logger;

public class APCare {
    public static final String APP_TITLE = "APCare";

    private static MainFrame mainFrame;
    private static LogManager logManager;
    private static Logger logger;

    public static void main(String[] args) {
//        org.apache.logging.log4j.Logger logger1 = org.apache.logging.log4j.LogManager.getLogger(APCare.class);
//
//        logger1.warn("Test debugging...");
//
//        UserEntity.EntityConfig config = new UserEntity.EntityConfig();
//
//        config.toEntity(new String[]{});
//
//        System.out.println(new APCare().getGreeting());

        /* Initialize app context */
        PersistenceFile.initPersistenceFile();
        AppContext.getContext();
        FontManager.initialize();
        JFrame.setDefaultLookAndFeelDecorated(true);
        FlatMacDarkLaf.setup();

        EventQueue.invokeLater(() -> {
            mainFrame = new MainFrame();
            mainFrame.setVisible(true);
            mainFrame.switchView(PanelView.LANDING_VIEW);
        });
    }

    public MainFrame getMainFrame() {
        return mainFrame;
    }

    public Container getMainFrameContentPane() {
        return mainFrame.getContentPane();
    }

    public static Logger getMainLogger() {
        return logger;
    }
}

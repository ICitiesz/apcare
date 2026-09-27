package com.islandstudio.apcare;

import com.formdev.flatlaf.themes.FlatMacDarkLaf;
import com.islandstudio.apcare.constant.io.PersistenceFile;
import com.islandstudio.apcare.constant.view.FontManager;
import com.islandstudio.apcare.constant.view.PanelView;
import com.islandstudio.apcare.core.AppContext;
import com.islandstudio.apcare.presentation.MainFrame;

import javax.swing.*;
import java.awt.*;

public class APCare {
    public static final String APP_TITLE = "APCare";

    private static MainFrame mainFrame;

    public static void main(String[] args) {
        /* Initialize app context */
        PersistenceFile.initPersistenceFile();
        AppContext.getContext();
        FontManager.initialize();
        JFrame.setDefaultLookAndFeelDecorated(true);
        FlatMacDarkLaf.setup();

        EventQueue.invokeLater(() -> {
            mainFrame = new MainFrame();
            mainFrame.setVisible(true);
            mainFrame.switchView(PanelView.LOADING_VIEW);
        });
    }

    public MainFrame getMainFrame() {
        return mainFrame;
    }

    public Container getMainFrameContentPane() {
        return mainFrame.getContentPane();
    }
}

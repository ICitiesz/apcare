package com.islandstudio.apcare.constant.view;

import java.awt.*;
import java.io.IOException;
import java.io.InputStream;

public final class FontManager {
    private static Font googleSansRegular;
    private static Font googleSansMedium;
    private static Font googleSansSemiBold;

    private static Font tempFont;

    public static synchronized void initialize() {
        registerGoogleSansRegular();
        registerGoogleSansMedium();
        registerGoogleSansSemiBold();
        registerTemp();
    }
    private static void registerGoogleSansRegular() {
        try (InputStream inputStream = FontManager.class.getClassLoader().getResourceAsStream("resources/fonts/GoogleSans-Regular.ttf")) {
            if (inputStream == null) return;

            googleSansRegular = Font.createFont(Font.TRUETYPE_FONT, inputStream);
        } catch (IOException | FontFormatException e) {
            e.printStackTrace();
        }
    }

    private static void registerGoogleSansMedium() {
        try (InputStream inputStream = FontManager.class.getClassLoader().getResourceAsStream("resources/fonts/GoogleSans-Medium.ttf")) {
            if (inputStream == null) return;

            googleSansMedium = Font.createFont(Font.TRUETYPE_FONT, inputStream);
        } catch (IOException | FontFormatException e) {
            e.printStackTrace();
        }
    }

    private static void registerGoogleSansSemiBold() {
        try (InputStream inputStream = FontManager.class.getClassLoader().getResourceAsStream("resources/fonts/GoogleSans-SemiBold.ttf")) {
            if (inputStream == null) return;

            googleSansSemiBold = Font.createFont(Font.TRUETYPE_FONT, inputStream);
        } catch (IOException | FontFormatException e) {
            e.printStackTrace();
        }
    }

    private static void registerTemp() {
        try (InputStream inputStream = FontManager.class.getClassLoader().getResourceAsStream("resources/fonts/Elsie-Regular.ttf")) {
            if (inputStream == null) return;

            tempFont = Font.createFont(Font.TRUETYPE_FONT, inputStream);
        } catch (IOException | FontFormatException e) {
            e.printStackTrace();
        }
    }

    public static Font getGoogleSansRegular() {
        return googleSansRegular;
    }

    public static Font getGoogleSansMedium() {
        return googleSansMedium;
    }

    public static Font getGoogleSansSemiBold() {
        return googleSansSemiBold;
    }

    public static Font getTempFont() {
        return tempFont;
    }
}

package com.islandstudio.apcare.constant.view;

import java.awt.*;
import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;
import java.util.function.Consumer;

public final class FontManager {
    private static final Font FALL_BACK_FONT = new Font("Segoe UI", Font.PLAIN, 12);
    private static Font googleSansRegular;
    private static Font googleSansMedium;
    private static Font googleSansSemiBold;
    private static Font gendyRegular;
    private static Font baiJamJureeBold;

    public static synchronized void initialize() {
        /* For labels */
        registerFont("resources/fonts/GoogleSans-Regular.ttf", font -> googleSansRegular = font); // Google Sans Regular
        registerFont("resources/fonts/GoogleSans-Medium.ttf", font -> googleSansMedium = font); // Google Sans Medium
        registerFont("resources/fonts/GoogleSans-SemiBold.ttf", font -> googleSansSemiBold = font); // Google Sans SemiBold

        /* For branding */
        registerFont("resources/fonts/gendy.regular.otf", font -> gendyRegular = font); // Gendy Regular
        registerFont("resources/fonts/bai-jamjuree.bold.ttf", font -> baiJamJureeBold = font); // Bai Jamjuree Bold
    }

    private static void registerFont(String fontPath, Consumer<Font> fontConsumer) {
        try (InputStream inputStream = FontManager.class.getClassLoader().getResourceAsStream(fontPath)) {
            if (inputStream == null) return;

            Font font = Font.createFont(Font.TRUETYPE_FONT, inputStream);

            fontConsumer.accept(font);
            GraphicsEnvironment graphicsEnvironment = GraphicsEnvironment.getLocalGraphicsEnvironment();

            graphicsEnvironment.registerFont(font);
        } catch (IOException | FontFormatException e) {
            e.printStackTrace();
        }
    }

    public static Font getGoogleSansRegular() {
        return Objects.requireNonNullElse(googleSansRegular, FALL_BACK_FONT);
    }

    public static Font getGoogleSansMedium() {
        return Objects.requireNonNullElse(googleSansMedium, FALL_BACK_FONT);
    }

    public static Font getGoogleSansSemiBold() {
        return Objects.requireNonNullElse(googleSansSemiBold, FALL_BACK_FONT);
    }

    public static Font getGendyRegular() {
        return Objects.requireNonNullElse(gendyRegular, FALL_BACK_FONT);
    }

    public static Font getBaiJamJureeBold() {
        return Objects.requireNonNullElse(baiJamJureeBold, FALL_BACK_FONT);
    }
}

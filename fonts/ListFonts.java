package fonts;

import java.awt.*;
public class ListFonts {
    public static void main(String[] args) {
        String[] fontNames = GraphicsEnvironment
        .getLocalGraphicsEnvironment()
        .getAvailableFontFamilyNames();

        for (String fontName : fontNames) {
            System.out.printf("%s\n", fontName);
        }
        System.out.println("There are total " +fontNames.length + " fonts");
    }
}


package net.littlebigcomeback;

import com.formdev.flatlaf.FlatDarkLaf;
import net.littlebigcomeback.ui.MainFrame;

public class Patcher {

    static void main() {
        FlatDarkLaf.setup();
        new MainFrame().setVisible(true);
    }
}

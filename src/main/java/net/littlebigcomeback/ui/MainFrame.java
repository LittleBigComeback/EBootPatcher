package net.littlebigcomeback.ui;

import com.formdev.flatlaf.util.SystemFileChooser;

import javax.swing.*;
import java.io.File;

public class MainFrame extends JFrame {

    public MainFrame() {
        super("EbootPatcher");
        setResizable(false);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(350, 150);

        final JButton open = new JButton("Open...");
        open.addActionListener(_ -> {
            final SystemFileChooser chooser = new SystemFileChooser();
            chooser.addChoosableFileFilter(new SystemFileChooser.FileNameExtensionFilter("PS4 SELF Files", "bin"));
            chooser.showOpenDialog(this);
            final File selected = chooser.getSelectedFile();
            if (selected != null) {
                
            }
        });

        add(open);
    }

}

package GUI;

import java.awt.Component;
import java.io.File;
import java.nio.file.Path;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;

/** Save-file prompt shared by the export actions. */
final class Exports {
    private Exports() {}

    /** Returns the chosen file, or null if cancelled. Asks before replacing an existing file. */
    static Path chooseFile(Component parent, String suggestedName) {
        JFileChooser chooser = new JFileChooser();
        chooser.setSelectedFile(new File(suggestedName.replaceAll("[\\\\/:*?\"<>|]", "_")));
        if (chooser.showSaveDialog(parent) != JFileChooser.APPROVE_OPTION) {
            return null;
        }
        File file = chooser.getSelectedFile();
        if (file.exists() && JOptionPane.showConfirmDialog(parent, file.getName() + " already exists. Replace it?",
                "Confirm", JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) {
            return null;
        }
        return file.toPath();
    }
}

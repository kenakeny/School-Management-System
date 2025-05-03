package schoolmanagement;

import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;

/** File access shared by the domain classes. */
final class DataStore {
    private DataStore() {}

    /** The data files live in the working directory unless -Dschool.data.dir says otherwise. */
    private static Path path(String name) {
        return Paths.get(System.getProperty("school.data.dir", "."), name).toAbsolutePath();
    }

    /** Writes to a temporary file first, so a failed save leaves the previous data intact. */
    static void save(String name, Object data) {
        Path target = path(name);
        try {
            Path temp = Files.createTempFile(target.getParent(), name, ".tmp");
            try {
                try (ObjectOutputStream out = new ObjectOutputStream(Files.newOutputStream(temp))) {
                    out.writeObject(data);
                }
                Files.move(temp, target, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
            } finally {
                Files.deleteIfExists(temp);
            }
        } catch (IOException e) {
            System.out.println("Error saving " + target + ": " + e);
        }
    }

    /**
     * Reads a saved list; a missing or empty file is an empty list. An unreadable file is copied
     * aside as *.corrupt first, because the next save would otherwise overwrite it.
     */
    @SuppressWarnings("unchecked")
    static <T> ArrayList<T> loadList(String name) {
        Path source = path(name);
        try {
            if (!Files.exists(source) || Files.size(source) == 0) {
                return new ArrayList<>();
            }
            // The raw stream is its own resource: the ObjectInputStream constructor throws on a bad header.
            try (InputStream raw = Files.newInputStream(source); ObjectInputStream in = new ObjectInputStream(raw)) {
                return (ArrayList<T>) in.readObject();
            }
        } catch (IOException | ClassNotFoundException | RuntimeException e) {  // damaged data can throw either
            System.out.println("Error loading " + source + ": " + e);
            try {
                Path backup = Files.createTempFile(source.getParent(), name + ".", ".corrupt");
                Files.copy(source, backup, StandardCopyOption.REPLACE_EXISTING);
                System.out.println("The unreadable file was kept as " + backup);
            } catch (IOException copyFailure) {
                System.out.println("Could not back up " + source + ": " + copyFailure);
            }
            return new ArrayList<>();
        }
    }

    /** One CSV line. Cells that a spreadsheet would run as a formula are prefixed with a quote. */
    static String csvRow(Object... cells) {
        StringBuilder row = new StringBuilder();
        for (int i = 0; i < cells.length; i++) {
            String cell = String.valueOf(cells[i]);
            if (!cell.isEmpty() && "=+-@\t\r".indexOf(cell.charAt(0)) >= 0) {
                cell = "'" + cell;
            }
            if (cell.contains(",") || cell.contains("\"") || cell.contains("\n") || cell.contains("\r")) {
                cell = "\"" + cell.replace("\"", "\"\"") + "\"";
            }
            row.append(i == 0 ? "" : ",").append(cell);
        }
        return row.toString();
    }
}

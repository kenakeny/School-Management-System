package GUI;

import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GraphicsEnvironment;
import java.awt.Insets;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Arrays;
import java.util.Locale;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JSeparator;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.JViewport;
import javax.swing.SwingConstants;
import javax.swing.UIManager;
import javax.swing.border.Border;
import javax.swing.border.TitledBorder;
import javax.swing.plaf.basic.BasicButtonUI;
import javax.swing.plaf.basic.BasicMenuBarUI;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;

/**
 * Shared Swing look-and-feel, palette, and component styling helpers.
 * Applied after NetBeans initComponents() so .form layouts remain intact.
 */
public final class UITheme {
    // Deep-navy / slate + crisp white surface + indigo accent palette.
    public static final Color NAVY = new Color(15, 23, 42);
    public static final Color SLATE_DARK = new Color(30, 41, 59);
    public static final Color SLATE_MID = new Color(51, 65, 85);
    public static final Color SLATE_LIGHT = new Color(100, 116, 139);
    public static final Color BORDER_LIGHT = new Color(226, 232, 240);
    public static final Color BORDER_INPUT = new Color(203, 213, 225);
    public static final Color BG_CANVAS = new Color(248, 250, 252);
    public static final Color SURFACE = Color.WHITE;
    public static final Color ROW_ALT = new Color(241, 245, 249);
    public static final Color INDIGO = new Color(79, 70, 229);
    public static final Color INDIGO_HOVER = new Color(67, 56, 202);
    public static final Color INDIGO_SOFT = new Color(238, 242, 255);
    public static final Color INDIGO_TEXT = new Color(55, 48, 163);
    public static final Color INDIGO_LINK_HOVER = new Color(129, 140, 248);
    public static final Color DANGER = new Color(220, 38, 38);
    public static final Color DANGER_HOVER = new Color(185, 28, 28);
    public static final Color SECONDARY_BG = new Color(226, 232, 240);
    public static final Color SECONDARY_HOVER = new Color(203, 213, 225);
    public static final Color DISABLED_BG = new Color(203, 213, 225);
    public static final Color DISABLED_FG = new Color(100, 116, 139);
    public static final Color TEXT_ON_DARK = new Color(248, 250, 252);
    public static final Color TEXT_MUTED_DARK = new Color(203, 213, 225);
    public static final Color TEXT_PRIMARY = NAVY;
    public static final Color TEXT_SECONDARY = new Color(71, 85, 105);

    private static final String SKIP_KEY = "uiTheme.skip";
    private static final String HOVER_KEY = "uiTheme.hoverListener";
    private static final String ENABLED_KEY = "uiTheme.enabledListener";
    private static final String STAT_VALUE_KEY = "uiTheme.statValue";

    private static final String FONT_FAMILY = resolveFontFamily();
    public static final Font FONT_TITLE = new Font(FONT_FAMILY, Font.BOLD, 22);
    public static final Font FONT_SUBTITLE = new Font(FONT_FAMILY, Font.PLAIN, 13);
    public static final Font FONT_SECTION = new Font(FONT_FAMILY, Font.BOLD, 14);
    public static final Font FONT_BODY = new Font(FONT_FAMILY, Font.PLAIN, 13);
    public static final Font FONT_BODY_BOLD = new Font(FONT_FAMILY, Font.BOLD, 13);
    public static final Font FONT_SMALL = new Font(FONT_FAMILY, Font.PLAIN, 12);
    public static final Font FONT_KPI_VALUE = new Font(FONT_FAMILY, Font.BOLD, 20);
    public static final Font FONT_KPI_LABEL = new Font(FONT_FAMILY, Font.BOLD, 11);

    private UITheme() {}

    private static String resolveFontFamily() {
        try {
            String[] available = GraphicsEnvironment.getLocalGraphicsEnvironment().getAvailableFontFamilyNames();
            if (Arrays.asList(available).contains("Segoe UI")) {
                return "Segoe UI";
            }
        } catch (Throwable ignored) {
            // Fall back safely in restricted or headless environments.
        }
        return Font.SANS_SERIF;
    }

    public static String fontFamily() {
        return FONT_FAMILY;
    }

    /** Installs Nimbus LAF (with clean fallback) and configures global UIManager defaults. */
    public static void install() {
        try {
            boolean installed = false;
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    installed = true;
                    break;
                }
            }
            if (!installed) {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            }
        } catch (Exception ignored) {
            // Leave current LAF active if Nimbus/system LAF cannot be initialized.
        }

        // Typography defaults.
        UIManager.put("defaultFont", FONT_BODY);
        UIManager.put("Label.font", FONT_BODY);
        UIManager.put("Button.font", FONT_BODY_BOLD);
        UIManager.put("TextField.font", FONT_BODY);
        UIManager.put("PasswordField.font", FONT_BODY);
        UIManager.put("TextArea.font", FONT_BODY);
        UIManager.put("ComboBox.font", FONT_BODY);
        UIManager.put("CheckBox.font", FONT_BODY);
        UIManager.put("Table.font", FONT_BODY);
        UIManager.put("TableHeader.font", FONT_BODY_BOLD);
        UIManager.put("Menu.font", FONT_BODY);
        UIManager.put("MenuItem.font", FONT_BODY);
        UIManager.put("MenuBar.font", FONT_BODY);
        UIManager.put("TabbedPane.font", FONT_BODY_BOLD);
        UIManager.put("TitledBorder.font", FONT_SECTION);
        UIManager.put("OptionPane.messageFont", FONT_BODY);
        UIManager.put("OptionPane.buttonFont", FONT_BODY_BOLD);

        // Nimbus palette tuning.
        UIManager.put("control", BG_CANVAS);
        UIManager.put("nimbusBase", NAVY);
        UIManager.put("nimbusFocus", INDIGO);
        UIManager.put("nimbusLightBackground", SURFACE);
        UIManager.put("nimbusSelectionBackground", INDIGO);
        UIManager.put("nimbusSelectedText", Color.WHITE);
        UIManager.put("info", INDIGO_SOFT);
        UIManager.put("text", TEXT_PRIMARY);

        // Padded inputs and crisp dialog / table defaults.
        Insets inputPad = new Insets(5, 8, 5, 8);
        UIManager.put("TextField.margin", inputPad);
        UIManager.put("PasswordField.margin", inputPad);
        UIManager.put("TextArea.margin", new Insets(6, 8, 6, 8));
        UIManager.put("OptionPane.background", SURFACE);
        UIManager.put("OptionPane.messageForeground", TEXT_PRIMARY);
        UIManager.put("Panel.background", BG_CANVAS);
        UIManager.put("ScrollPane.background", SURFACE);
        UIManager.put("Table.rowHeight", 28);
        UIManager.put("Table.showGrid", Boolean.TRUE);
        UIManager.put("Table.gridColor", BORDER_LIGHT);
        UIManager.put("Table.alternateRowColor", ROW_ALT);
        UIManager.put("Table.selectionBackground", INDIGO_SOFT);
        UIManager.put("Table.selectionForeground", INDIGO_TEXT);
    }

    /** Styles a JFrame after initComponents(), fixes focus flags, and centers it on screen. */
    public static void styleFrame(JFrame frame, String title) {
        if (title != null) {
            frame.setTitle(title);
        }
        // Clear NetBeans form flags that prevented child windows and dialogs from focusing cleanly.
        frame.setAlwaysOnTop(false);
        frame.setAutoRequestFocus(true);
        frame.setFocusableWindowState(true);
        frame.getContentPane().setBackground(NAVY);
        applyTheme(frame.getContentPane());
        if (frame.getJMenuBar() != null) {
            styleMenuBar(frame.getJMenuBar());
        }
        frame.setLocationRelativeTo(null);
    }

    /** Styles a JDialog after components are added without overriding owner positioning. */
    public static void styleDialog(JDialog dialog, String title) {
        if (title != null) {
            dialog.setTitle(title);
        }
        dialog.getContentPane().setBackground(BG_CANVAS);
        applyTheme(dialog.getContentPane());
    }

    public static void stylePrimaryButton(JButton button) {
        styleButton(button, INDIGO, INDIGO_HOVER, Color.WHITE,
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(INDIGO_HOVER, 1),
                        BorderFactory.createEmptyBorder(7, 16, 7, 16)));
    }

    public static void styleSecondaryButton(JButton button) {
        styleButton(button, SECONDARY_BG, SECONDARY_HOVER, TEXT_PRIMARY,
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(BORDER_INPUT, 1),
                        BorderFactory.createEmptyBorder(7, 16, 7, 16)));
    }

    public static void styleDangerButton(JButton button) {
        styleButton(button, DANGER, DANGER_HOVER, Color.WHITE,
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(DANGER_HOVER, 1),
                        BorderFactory.createEmptyBorder(7, 16, 7, 16)));
    }

    /** Styles a transparent inline action link (e.g., Sign-up / Sign in). */
    public static void styleLinkButton(JButton button) {
        markSkipped(button);
        removeOldListeners(button);
        button.setFont(new Font(FONT_FAMILY, Font.BOLD, 12));
        button.setForeground(TEXT_MUTED_DARK);
        button.setBorder(BorderFactory.createEmptyBorder(2, 4, 2, 4));
        button.setContentAreaFilled(false);
        button.setOpaque(false);
        button.setFocusPainted(false);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        MouseAdapter hover = new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                if (button.isEnabled()) {
                    button.setForeground(INDIGO_LINK_HOVER);
                }
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setForeground(TEXT_MUTED_DARK);
            }
        };
        button.addMouseListener(hover);
        button.putClientProperty(HOVER_KEY, hover);
    }

    /** Styles a dashboard tile panel as a crisp white card with a colored top bar and clean icon surface. */
    public static void styleDashboardTile(JPanel tile, JButton button, Color accent, Color hoverAccent) {
        markSkipped(tile);
        tile.setBackground(SURFACE);
        tile.setOpaque(true);
        tile.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(3, 1, 1, 1, accent),
                BorderFactory.createEmptyBorder(4, 4, 4, 4)));
        for (Component child : tile.getComponents()) {
            if (child instanceof JLabel label) {
                markSkipped(label);
                label.setOpaque(false);
            }
        }
        styleButton(button, accent, hoverAccent, Color.WHITE,
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(hoverAccent, 1),
                        BorderFactory.createEmptyBorder(6, 6, 6, 6)));
        button.setFont(new Font(FONT_FAMILY, Font.BOLD, 14));
    }

    private static void styleButton(JButton button, Color bg, Color hoverBg, Color fg, Border border) {
        markSkipped(button);
        removeOldListeners(button);
        // BasicButtonUI renders flat solid colors reliably instead of Nimbus gradient overrides.
        button.setUI(new BasicButtonUI());
        button.setFont(FONT_BODY_BOLD);
        button.setBorder(border);
        button.setOpaque(true);
        button.setContentAreaFilled(true);
        button.setFocusPainted(false);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        applyButtonStateColors(button, bg, fg);

        MouseAdapter hover = new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                if (button.isEnabled()) {
                    button.setBackground(hoverBg);
                }
            }

            @Override
            public void mouseExited(MouseEvent e) {
                applyButtonStateColors(button, bg, fg);
            }
        };
        java.beans.PropertyChangeListener enabledSync = evt -> {
            if ("enabled".equals(evt.getPropertyName())) {
                applyButtonStateColors(button, bg, fg);
                button.setCursor(button.isEnabled()
                        ? Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
                        : Cursor.getDefaultCursor());
            }
        };
        button.addMouseListener(hover);
        button.addPropertyChangeListener("enabled", enabledSync);
        button.putClientProperty(HOVER_KEY, hover);
        button.putClientProperty(ENABLED_KEY, enabledSync);
    }

    private static void applyButtonStateColors(JButton button, Color bg, Color fg) {
        if (button.isEnabled()) {
            button.setBackground(bg);
            button.setForeground(fg);
        } else {
            button.setBackground(DISABLED_BG);
            button.setForeground(DISABLED_FG);
        }
    }

    private static void removeOldListeners(JButton button) {
        Object oldHover = button.getClientProperty(HOVER_KEY);
        if (oldHover instanceof MouseAdapter adapter) {
            button.removeMouseListener(adapter);
        }
        Object oldEnabled = button.getClientProperty(ENABLED_KEY);
        if (oldEnabled instanceof java.beans.PropertyChangeListener listener) {
            button.removePropertyChangeListener("enabled", listener);
        }
    }

    /** Styles a JTable with row height 28, alternating stripes, bold navy header, and clean gridlines. */
    public static void styleTable(JTable table) {
        markSkipped(table);
        table.setFont(FONT_BODY);
        table.setRowHeight(28);
        table.setRowMargin(0);
        table.setIntercellSpacing(new Dimension(1, 1));
        table.setShowGrid(true);
        table.setGridColor(BORDER_LIGHT);
        table.setBackground(SURFACE);
        table.setForeground(TEXT_PRIMARY);
        table.setSelectionBackground(INDIGO_SOFT);
        table.setSelectionForeground(INDIGO_TEXT);
        table.setFillsViewportHeight(true);

        JTableHeader header = table.getTableHeader();
        if (header != null) {
            header.setReorderingAllowed(false);
            header.setPreferredSize(new Dimension(header.getPreferredSize().width, 34));
            header.setDefaultRenderer(new HeaderRenderer());
        }

        StripedCellRenderer cellRenderer = new StripedCellRenderer();
        for (Class<?> type : new Class<?>[] {
            Object.class, String.class, Number.class, Float.class, Double.class, Integer.class
        }) {
            table.setDefaultRenderer(type, cellRenderer);
        }

        Container parent = table.getParent();
        if (parent instanceof JViewport viewport) {
            viewport.setBackground(SURFACE);
            if (viewport.getParent() instanceof JScrollPane scrollPane) {
                scrollPane.setBorder(BorderFactory.createLineBorder(BORDER_LIGHT, 1));
                scrollPane.getViewport().setBackground(SURFACE);
            }
        }
    }

    public static void styleMenuBar(JMenuBar bar) {
        markSkipped(bar);
        // BasicMenuBarUI paints solid deep navy cleanly instead of Nimbus's gray gradient.
        bar.setUI(new BasicMenuBarUI());
        bar.setBackground(NAVY);
        bar.setOpaque(true);
        bar.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, INDIGO));
        for (int i = 0; i < bar.getMenuCount(); i++) {
            JMenu menu = bar.getMenu(i);
            if (menu == null) {
                continue;
            }
            menu.setOpaque(false);
            menu.setFont(FONT_BODY_BOLD);
            menu.setForeground(TEXT_ON_DARK);
            menu.setBackground(NAVY);
            menu.setBorder(BorderFactory.createEmptyBorder(5, 12, 5, 12));
            for (int j = 0; j < menu.getItemCount(); j++) {
                JMenuItem item = menu.getItem(j);
                if (item != null) {
                    item.setFont(FONT_BODY);
                }
            }
        }
    }

    /** Builds a deep-navy header banner with an indigo bottom accent line. */
    public static JPanel createHeaderPanel(String title, String subtitle) {
        JPanel header = new JPanel(new java.awt.BorderLayout(0, 4));
        markSkipped(header);
        header.setBackground(NAVY);
        header.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 3, 0, INDIGO),
                BorderFactory.createEmptyBorder(14, 22, 14, 22)));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(FONT_TITLE);
        titleLabel.setForeground(TEXT_ON_DARK);
        markSkipped(titleLabel);
        header.add(titleLabel, java.awt.BorderLayout.NORTH);

        if (subtitle != null && !subtitle.isEmpty()) {
            JLabel subLabel = new JLabel(subtitle);
            subLabel.setFont(FONT_SUBTITLE);
            subLabel.setForeground(TEXT_MUTED_DARK);
            markSkipped(subLabel);
            header.add(subLabel, java.awt.BorderLayout.SOUTH);
        }
        return header;
    }

    /** Builds a crisp white KPI summary card with a top accent bar. */
    public static JPanel createStatCard(String label, String initialValue) {
        return createStatCard(label, initialValue, INDIGO);
    }

    public static JPanel createStatCard(String label, String initialValue, Color accent) {
        JPanel card = new JPanel(new java.awt.BorderLayout(0, 4));
        markSkipped(card);
        card.setBackground(SURFACE);
        card.setOpaque(true);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(3, 1, 1, 1, accent),
                BorderFactory.createEmptyBorder(10, 14, 10, 14)));

        JLabel caption = new JLabel(label.toUpperCase(Locale.ROOT));
        caption.setFont(FONT_KPI_LABEL);
        caption.setForeground(SLATE_LIGHT);
        markSkipped(caption);

        JLabel value = new JLabel(initialValue);
        value.setFont(FONT_KPI_VALUE);
        value.setForeground(NAVY);
        markSkipped(value);

        card.add(caption, java.awt.BorderLayout.NORTH);
        card.add(value, java.awt.BorderLayout.CENTER);
        card.putClientProperty(STAT_VALUE_KEY, value);
        return card;
    }

    public static void setStatValue(JPanel card, String text) {
        Object ref = card.getClientProperty(STAT_VALUE_KEY);
        if (ref instanceof JLabel value) {
            value.setText(text);
        }
    }

    public static void markSkipped(JComponent component) {
        component.putClientProperty(SKIP_KEY, Boolean.TRUE);
    }

    /**
     * Recursively polishes existing NetBeans-generated components without altering
     * layout managers, component sizes, or AbsoluteLayout constraints.
     */
    public static void applyTheme(Container root) {
        applyRecursive(root, isDarkColor(root.getBackground()));
    }

    private static void applyRecursive(Container container, boolean parentDark) {
        for (Component comp : container.getComponents()) {
            if (comp instanceof JComponent jc && Boolean.TRUE.equals(jc.getClientProperty(SKIP_KEY))) {
                continue;
            }
            boolean childDark = parentDark;

            if (comp instanceof JPanel panel) {
                Color bg = panel.getBackground();
                if (isOldDark(bg)) {
                    panel.setBackground(NAVY);
                    childDark = true;
                } else if (isOldLightCard(bg)) {
                    panel.setBackground(SURFACE);
                    if (parentDark) {
                        panel.setBorder(BorderFactory.createMatteBorder(1, 3, 1, 1, INDIGO));
                    } else {
                        panel.setBorder(BorderFactory.createEmptyBorder());
                    }
                    childDark = false;
                } else if (isOldBlue(bg)) {
                    panel.setBackground(SLATE_DARK);
                    childDark = true;
                } else if (panel.isOpaque()) {
                    childDark = isDarkColor(bg);
                }
                refreshTitledBorder(panel, childDark);
                applyRecursive(panel, childDark);
            } else if (comp instanceof JScrollPane scroll) {
                scroll.setBorder(BorderFactory.createLineBorder(parentDark ? SLATE_MID : BORDER_LIGHT, 1));
                scroll.getViewport().setBackground(parentDark ? NAVY : SURFACE);
                applyRecursive(scroll, parentDark);
            } else if (comp instanceof JTable table) {
                styleTable(table);
            } else if (comp instanceof JPasswordField || comp instanceof JTextField) {
                JTextField tf = (JTextField) comp;
                // Keep borderless read-only header display fields blended into the navy banner.
                if (!tf.isEditable() && tf.getBorder() == null) {
                    tf.setBackground(NAVY);
                    tf.setForeground(TEXT_ON_DARK);
                    tf.setFont(adaptFont(tf.getFont(), true));
                } else {
                    tf.setBackground(SURFACE);
                    tf.setForeground(TEXT_PRIMARY);
                    tf.setCaretColor(NAVY);
                    tf.setFont(FONT_BODY);
                    tf.setBorder(BorderFactory.createCompoundBorder(
                            BorderFactory.createLineBorder(BORDER_INPUT, 1),
                            BorderFactory.createEmptyBorder(2, 7, 2, 7)));
                }
            } else if (comp instanceof JTextArea area) {
                area.setBackground(SURFACE);
                area.setForeground(TEXT_PRIMARY);
                area.setCaretColor(NAVY);
                area.setFont(FONT_BODY);
                area.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(BORDER_INPUT, 1),
                        BorderFactory.createEmptyBorder(6, 8, 6, 8)));
            } else if (comp instanceof JComboBox<?> combo) {
                combo.setBackground(SURFACE);
                combo.setForeground(TEXT_PRIMARY);
                combo.setFont(FONT_BODY);
            } else if (comp instanceof JCheckBox check) {
                check.setOpaque(false);
                check.setFont(FONT_BODY);
                check.setForeground(parentDark ? TEXT_ON_DARK : TEXT_PRIMARY);
            } else if (comp instanceof JButton button) {
                if (button.isContentAreaFilled()) {
                    styleSecondaryButton(button);
                } else {
                    styleLinkButton(button);
                }
            } else if (comp instanceof JSeparator sep) {
                if (isOldBlue(sep.getBackground()) || isOldBlue(sep.getForeground())) {
                    sep.setBackground(INDIGO);
                    sep.setForeground(INDIGO);
                }
            } else if (comp instanceof JLabel label) {
                if (label.getIcon() == null) {
                    Font existing = label.getFont();
                    boolean keepBold = existing != null && (existing.isBold() || existing.getSize() >= 18);
                    label.setFont(adaptFont(existing, keepBold));
                    if (isOldDark(label.getBackground())) {
                        label.setBackground(NAVY);
                    }
                    label.setForeground(parentDark ? TEXT_ON_DARK : TEXT_PRIMARY);
                }
            } else if (comp instanceof Container nested) {
                applyRecursive(nested, childDark);
            }
        }
    }

    private static void refreshTitledBorder(JPanel panel, boolean dark) {
        if (panel.getBorder() instanceof TitledBorder tb) {
            panel.setBorder(BorderFactory.createTitledBorder(
                    BorderFactory.createLineBorder(dark ? SLATE_MID : BORDER_LIGHT, 1),
                    tb.getTitle(),
                    tb.getTitleJustification(),
                    tb.getTitlePosition(),
                    FONT_SECTION,
                    dark ? TEXT_ON_DARK : NAVY));
        }
    }

    private static Font adaptFont(Font existing, boolean bold) {
        int size = existing == null ? 13 : existing.getSize();
        int style = existing == null ? (bold ? Font.BOLD : Font.PLAIN) : (bold ? Font.BOLD : existing.getStyle());
        return new Font(FONT_FAMILY, style, size);
    }

    private static boolean isDarkColor(Color c) {
        if (c == null) {
            return false;
        }
        return (0.299 * c.getRed() + 0.587 * c.getGreen() + 0.114 * c.getBlue()) < 110;
    }

    private static boolean isOldDark(Color c) {
        return c != null && c.getRed() < 45 && c.getGreen() < 45 && c.getBlue() < 55;
    }

    private static boolean isOldLightCard(Color c) {
        return c != null && c.getRed() == 222 && c.getGreen() == 222 && c.getBlue() == 222;
    }

    private static boolean isOldBlue(Color c) {
        return c != null && c.getRed() < 50 && c.getGreen() > 90 && c.getGreen() < 150 && c.getBlue() > 210;
    }

    private static final class HeaderRenderer extends DefaultTableCellRenderer {
        HeaderRenderer() {
            setOpaque(true);
            setBackground(NAVY);
            setForeground(Color.WHITE);
            setFont(FONT_BODY_BOLD);
            setHorizontalAlignment(SwingConstants.LEFT);
            setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createMatteBorder(0, 0, 2, 0, INDIGO),
                    BorderFactory.createEmptyBorder(0, 10, 0, 10)));
        }

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                boolean isSelected, boolean hasFocus, int row, int column) {
            super.getTableCellRendererComponent(table, value, false, false, row, column);
            setBackground(NAVY);
            setForeground(Color.WHITE);
            setFont(FONT_BODY_BOLD);
            return this;
        }
    }

    private static final class StripedCellRenderer extends DefaultTableCellRenderer {
        StripedCellRenderer() {
            setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
        }

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                boolean isSelected, boolean hasFocus, int row, int column) {
            Object display = value;
            if (value instanceof Double d) {
                display = Double.isNaN(d) ? "N/A" : String.format(Locale.ROOT, "%.2f", d);
            } else if (value instanceof Float f) {
                display = Float.isNaN(f) ? "N/A" : String.format(Locale.ROOT, "%.2f", f);
            }
            super.getTableCellRendererComponent(table, display == null ? "" : display, isSelected, hasFocus, row, column);
            setFont(FONT_BODY);
            setHorizontalAlignment(value instanceof Number ? SwingConstants.RIGHT : SwingConstants.LEFT);
            setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
            if (isSelected) {
                setBackground(INDIGO_SOFT);
                setForeground(INDIGO_TEXT);
            } else {
                setBackground(row % 2 == 0 ? SURFACE : ROW_ALT);
                setForeground(TEXT_PRIMARY);
            }
            return this;
        }
    }
}

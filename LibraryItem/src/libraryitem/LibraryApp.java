package libraryitem;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.util.Locale;

public class LibraryApp extends JFrame {
    private final DefaultListModel<LibraryItem> model = new DefaultListModel<>();
    private final JTable table;
    private final LibraryTableModel tableModel;
    private final JTextField searchField = new JTextField(22);
    private final JLabel totalValue = new JLabel("0");
    private final JLabel availableValue = new JLabel("0");
    private final JLabel borrowedValue = new JLabel("0");
    private final JLabel booksValue = new JLabel("0");
    private final Color navy = new Color(25, 39, 64);
    private final Color teal = new Color(31, 157, 146);
    private final Color page = new Color(245, 247, 251);
    private final Color ink = new Color(43, 55, 75);

    public LibraryApp() {
        setTitle("Library Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(900, 620));
        setSize(1120, 720);
        setLocationRelativeTo(null);
        getContentPane().setBackground(page);
        setLayout(new BorderLayout());

        tableModel = new LibraryTableModel();
        table = new JTable(tableModel);
        buildInterface();
        refreshData();
    }

    private void buildInterface() {
        JPanel sidebar = new JPanel();
        sidebar.setBackground(navy);
        sidebar.setPreferredSize(new Dimension(220, 0));
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(new EmptyBorder(28, 18, 22, 18));

        JLabel logo = new JLabel("  BOOKSHELF");
        logo.setForeground(Color.WHITE);
        logo.setFont(new Font("SansSerif", Font.BOLD, 21));
        logo.setAlignmentX(Component.LEFT_ALIGNMENT);
        sidebar.add(logo);
        JLabel sub = new JLabel("  LIBRARY MANAGER");
        sub.setForeground(new Color(167, 184, 207));
        sub.setFont(new Font("SansSerif", Font.PLAIN, 10));
        sub.setBorder(new EmptyBorder(7, 0, 35, 0));
        sub.setAlignmentX(Component.LEFT_ALIGNMENT);
        sidebar.add(sub);

        sidebar.add(sideLabel("WORKSPACE"));
        sidebar.add(Box.createVerticalStrut(10));
        sidebar.add(navButton("▦   Dashboard", true));
        sidebar.add(Box.createVerticalStrut(8));
        sidebar.add(navButton("▤   All items", false));
        sidebar.add(Box.createVerticalStrut(8));
        sidebar.add(navButton("＋   Add a book", false, e -> addBook()));
        sidebar.add(Box.createVerticalStrut(8));
        sidebar.add(navButton("＋   Add a magazine", false, e -> addMagazine()));
        sidebar.add(Box.createVerticalGlue());

        JLabel footer = new JLabel("<html><font color='#A7B8CF'>LIBRARY SYSTEM</font><br><font color='white'>Manage • Organize • Read</font></html>");
        footer.setFont(new Font("SansSerif", Font.PLAIN, 11));
        footer.setAlignmentX(Component.LEFT_ALIGNMENT);
        sidebar.add(footer);
        add(sidebar, BorderLayout.WEST);

        JPanel main = new JPanel(new BorderLayout(0, 18));
        main.setBackground(page);
        main.setBorder(new EmptyBorder(25, 30, 26, 30));
        add(main, BorderLayout.CENTER);

        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        JPanel titles = new JPanel();
        titles.setOpaque(false);
        titles.setLayout(new BoxLayout(titles, BoxLayout.Y_AXIS));
        JLabel heading = new JLabel("Dashboard");
        heading.setFont(new Font("SansSerif", Font.BOLD, 27));
        heading.setForeground(navy);
        JLabel subtitle = new JLabel("Manage your library collection in one place.");
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subtitle.setForeground(new Color(122, 133, 150));
        titles.add(heading);
        titles.add(Box.createVerticalStrut(5));
        titles.add(subtitle);
        header.add(titles, BorderLayout.WEST);

        JButton addBtn = primaryButton("+  Add new item");
        addBtn.addActionListener(e -> chooseAddType());
        header.add(addBtn, BorderLayout.EAST);
        main.add(header, BorderLayout.NORTH);

        JPanel center = new JPanel(new BorderLayout(0, 18));
        center.setOpaque(false);
        JPanel stats = new JPanel(new GridLayout(1, 4, 13, 0));
        stats.setOpaque(false);
        stats.add(statCard("TOTAL ITEMS", totalValue, "Books & magazines", new Color(75, 111, 180)));
        stats.add(statCard("AVAILABLE", availableValue, "Ready to borrow", teal));
        stats.add(statCard("BORROWED", borrowedValue, "Currently on loan", new Color(224, 155, 62)));
        stats.add(statCard("BOOKS", booksValue, "In your collection", new Color(133, 101, 181)));
        center.add(stats, BorderLayout.NORTH);

        JPanel collection = new JPanel(new BorderLayout(0, 14));
        collection.setBackground(Color.WHITE);
        collection.setBorder(new CompoundBorder(new LineBorder(new Color(229, 233, 240)), new EmptyBorder(18, 18, 16, 18)));

        JPanel tableHeader = new JPanel(new BorderLayout());
        tableHeader.setOpaque(false);
        JLabel listTitle = new JLabel("Library collection");
        listTitle.setFont(new Font("SansSerif", Font.BOLD, 18));
        listTitle.setForeground(navy);
        tableHeader.add(listTitle, BorderLayout.WEST);

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        searchPanel.setOpaque(false);
        searchField.setFont(new Font("SansSerif", Font.PLAIN, 13));
        searchField.setPreferredSize(new Dimension(210, 34));
        searchField.setBorder(new CompoundBorder(new LineBorder(new Color(220, 226, 235)), new EmptyBorder(5, 9, 5, 9)));
        searchField.setToolTipText("Search by title, author or type");
        searchField.addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) { tableModel.setFilter(searchField.getText()); }
        });
        searchPanel.add(new JLabel("⌕"));
        searchPanel.add(searchField);
        tableHeader.add(searchPanel, BorderLayout.EAST);
        collection.add(tableHeader, BorderLayout.NORTH);

        table.setRowHeight(43);
        table.setFont(new Font("SansSerif", Font.PLAIN, 13));
        table.setForeground(ink);
        table.setGridColor(new Color(239, 242, 247));
        table.setShowVerticalLines(false);
        table.setSelectionBackground(new Color(226, 242, 240));
        table.setSelectionForeground(navy);
        table.setFillsViewportHeight(true);
        table.setIntercellSpacing(new Dimension(0, 1));
        JTableHeader th = table.getTableHeader();
        th.setFont(new Font("SansSerif", Font.BOLD, 12));
        th.setForeground(new Color(103, 116, 136));
        th.setBackground(new Color(247, 249, 252));
        th.setPreferredSize(new Dimension(0, 39));
        th.setBorder(new MatteBorder(0, 0, 1, 0, new Color(230, 234, 241)));
        table.getColumnModel().getColumn(0).setPreferredWidth(210);
        table.getColumnModel().getColumn(1).setPreferredWidth(100);
        table.getColumnModel().getColumn(2).setPreferredWidth(180);
        table.getColumnModel().getColumn(3).setPreferredWidth(110);
        table.getColumnModel().getColumn(3).setCellRenderer(new StatusRenderer());

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(new LineBorder(new Color(235, 238, 243)));
        collection.add(scroll, BorderLayout.CENTER);

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.LEFT, 9, 0));
        actions.setOpaque(false);
        JButton borrow = secondaryButton("Borrow selected");
        JButton giveBack = secondaryButton("Return selected");
        JButton delete = dangerButton("Remove item");
        borrow.addActionListener(e -> borrowItem());
        giveBack.addActionListener(e -> returnItem());
        delete.addActionListener(e -> removeItem());
        actions.add(borrow);
        actions.add(giveBack);
        actions.add(delete);
        collection.add(actions, BorderLayout.SOUTH);

        center.add(collection, BorderLayout.CENTER);
        main.add(center, BorderLayout.CENTER);
    }

    private JLabel sideLabel(String text) {
        JLabel l = new JLabel(text);
        l.setForeground(new Color(133, 153, 180));
        l.setFont(new Font("SansSerif", Font.BOLD, 10));
        l.setAlignmentX(Component.LEFT_ALIGNMENT);
        return l;
    }

    private JButton navButton(String text, boolean active) { return navButton(text, active, null); }
    private JButton navButton(String text, boolean active, ActionListener action) {
        JButton b = new JButton(text);
        b.setHorizontalAlignment(SwingConstants.LEFT);
        b.setMaximumSize(new Dimension(190, 42));
        b.setPreferredSize(new Dimension(184, 42));
        b.setFont(new Font("SansSerif", Font.BOLD, 12));
        b.setForeground(active ? Color.WHITE : new Color(190, 202, 219));
        b.setBackground(active ? new Color(44, 65, 96) : navy);
        b.setBorder(new EmptyBorder(0, 12, 0, 8));
        b.setFocusPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        if (action != null) b.addActionListener(action);
        else if (!active) b.addActionListener(e -> {
            if (text.contains("All items")) { searchField.setText(""); tableModel.setFilter(""); }
        });
        b.setAlignmentX(Component.LEFT_ALIGNMENT);
        return b;
    }

    private JPanel statCard(String title, JLabel value, String note, Color accent) {
        JPanel card = new JPanel(new BorderLayout(0, 7));
        card.setBackground(Color.WHITE);
        card.setBorder(new CompoundBorder(new LineBorder(new Color(229, 233, 240)), new EmptyBorder(15, 15, 13, 15)));
        JLabel name = new JLabel(title);
        name.setFont(new Font("SansSerif", Font.BOLD, 10));
        name.setForeground(new Color(127, 139, 157));
        value.setFont(new Font("SansSerif", Font.BOLD, 27));
        value.setForeground(navy);
        JLabel hint = new JLabel(note);
        hint.setFont(new Font("SansSerif", Font.PLAIN, 11));
        hint.setForeground(new Color(145, 154, 169));
        JPanel bottom = new JPanel(new BorderLayout());
        bottom.setOpaque(false);
        bottom.add(value, BorderLayout.WEST);
        JLabel dot = new JLabel("●");
        dot.setForeground(accent);
        bottom.add(dot, BorderLayout.EAST);
        card.add(name, BorderLayout.NORTH);
        card.add(bottom, BorderLayout.CENTER);
        card.add(hint, BorderLayout.SOUTH);
        return card;
    }

    private JButton primaryButton(String text) {
        JButton b = new JButton(text);
        b.setBackground(teal); b.setForeground(Color.WHITE);
        b.setFont(new Font("SansSerif", Font.BOLD, 13));
        b.setFocusPainted(false); b.setBorder(new EmptyBorder(11, 17, 11, 17));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }
    private JButton secondaryButton(String text) {
        JButton b = new JButton(text);
        b.setBackground(new Color(235, 246, 245)); b.setForeground(new Color(29, 119, 112));
        b.setFont(new Font("SansSerif", Font.BOLD, 12));
        b.setFocusPainted(false); b.setBorder(new CompoundBorder(new LineBorder(new Color(207, 232, 228)), new EmptyBorder(8, 12, 8, 12)));
        return b;
    }
    private JButton dangerButton(String text) {
        JButton b = new JButton(text);
        b.setBackground(new Color(255, 242, 241)); b.setForeground(new Color(190, 75, 69));
        b.setFont(new Font("SansSerif", Font.BOLD, 12));
        b.setFocusPainted(false); b.setBorder(new CompoundBorder(new LineBorder(new Color(245, 218, 216)), new EmptyBorder(8, 12, 8, 12)));
        return b;
    }

    private void chooseAddType() {
        Object[] options = {"Book", "Magazine", "Cancel"};
        int choice = JOptionPane.showOptionDialog(this, "What would you like to add?", "Add new item",
                JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE, null, options, options[0]);
        if (choice == 0) addBook();
        if (choice == 1) addMagazine();
    }

    private String inputDialog(String label) {
        JTextField field = new JTextField(22);
        JPanel p = new JPanel(new BorderLayout(0, 8));
        p.add(new JLabel(label), BorderLayout.NORTH);
        p.add(field, BorderLayout.CENTER);
        int result = JOptionPane.showConfirmDialog(this, p, "New library item", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (result != JOptionPane.OK_OPTION) return null;
        String value = field.getText().trim();
        if (value.isEmpty()) { showError("This field cannot be empty."); return null; }
        return value;
    }

    private void addBook() {
        String title = inputDialog("Book title");
        if (title == null) return;
        String author = inputDialog("Author name");
        if (author == null) return;
        try { model.addElement(new Book(title, author)); refreshData(); }
        catch (IllegalArgumentException ex) { showError(ex.getMessage()); }
    }

    private void addMagazine() {
        String title = inputDialog("Magazine title");
        if (title == null) return;
        String issue = inputDialog("Issue number");
        if (issue == null) return;
        try {
            int number = Integer.parseInt(issue);
            if (number <= 0) throw new IllegalArgumentException();
            model.addElement(new Magazine(title, number));
            refreshData();
        } catch (IllegalArgumentException ex) { showError("Issue number must be a whole number greater than zero."); }
    }

    private LibraryItem selectedItem() {
        int row = table.getSelectedRow();
        if (row < 0) { showMessage("Please select an item from the table first."); return null; }
        return tableModel.getItem(table.convertRowIndexToModel(row));
    }

    private void borrowItem() {
        LibraryItem item = selectedItem();
        if (item == null) return;
        if (item.isBorrowed()) { showMessage("This item is already borrowed."); return; }
        item.setBorrowed(true); refreshData();
        showMessage("“" + item.getTitle() + "” has been borrowed successfully.");
    }

    private void returnItem() {
        LibraryItem item = selectedItem();
        if (item == null) return;
        if (!item.isBorrowed()) { showMessage("This item is already available."); return; }
        String input = JOptionPane.showInputDialog(this, "How many days late? Enter 0 if returned on time:", "0");
        if (input == null) return;
        try {
            int days = Integer.parseInt(input.trim());
            if (days < 0) throw new NumberFormatException();
            double fee = item.calculateLateFee(days);
            item.setBorrowed(false); refreshData();
            showMessage(String.format(Locale.US, "Item returned successfully.%nLate fee: %.2f EGP", fee));
        } catch (NumberFormatException ex) { showError("Enter a whole number of days (0 or more)."); }
    }

    private void removeItem() {
        LibraryItem item = selectedItem();
        if (item == null) return;
        int confirm = JOptionPane.showConfirmDialog(this, "Remove “" + item.getTitle() + "” from the library?", "Confirm removal", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            for (int i = 0; i < model.size(); i++) if (model.get(i) == item) { model.remove(i); break; }
            refreshData();
        }
    }

    private void refreshData() {
        int total = model.size(), borrowed = 0, books = 0;
        for (int i = 0; i < model.size(); i++) {
            LibraryItem item = model.get(i);
            if (item.isBorrowed()) borrowed++;
            if (item instanceof Book) books++;
        }
        totalValue.setText(String.valueOf(total));
        availableValue.setText(String.valueOf(total - borrowed));
        borrowedValue.setText(String.valueOf(borrowed));
        booksValue.setText(String.valueOf(books));
        tableModel.fireTableDataChanged();
    }

    private void showMessage(String msg) { JOptionPane.showMessageDialog(this, msg, "Library", JOptionPane.INFORMATION_MESSAGE); }
    private void showError(String msg) { JOptionPane.showMessageDialog(this, msg, "Please check", JOptionPane.ERROR_MESSAGE); }

    private class LibraryTableModel extends AbstractTableModel {
        private final String[] columns = {"TITLE", "TYPE", "AUTHOR / ISSUE", "STATUS"};
        private String filter = "";
        public int getRowCount() {
            int count = 0;
            for (int i = 0; i < model.size(); i++) if (matches(model.get(i))) count++;
            return count;
        }
        public int getColumnCount() { return columns.length; }
        public String getColumnName(int col) { return columns[col]; }
        public Object getValueAt(int row, int col) {
            LibraryItem item = getItem(row);
            if (col == 0) return item.getTitle();
            if (col == 1) return item instanceof Book ? "Book" : "Magazine";
            if (col == 2) return item instanceof Book ? ((Book)item).getAuthor() : "Issue " + ((Magazine)item).getIssueNember();
            return item.isBorrowed() ? "Borrowed" : "Available";
        }
        LibraryItem getItem(int row) {
            int visible = 0;
            for (int i = 0; i < model.size(); i++) {
                LibraryItem item = model.get(i);
                if (matches(item)) {
                    if (visible == row) return item;
                    visible++;
                }
            }
            return null;
        }
        void setFilter(String value) { filter = value == null ? "" : value.trim().toLowerCase(); fireTableDataChanged(); }
        private boolean matches(LibraryItem item) {
            if (filter.isEmpty()) return true;
            String extra = item instanceof Book ? ((Book)item).getAuthor() : "magazine " + ((Magazine)item).getIssueNember();
            return item.getTitle().toLowerCase().contains(filter) || extra.toLowerCase().contains(filter)
                    || (item instanceof Book ? "book" : "magazine").contains(filter);
        }
    }

    private class StatusRenderer extends DefaultTableCellRenderer {
        public Component getTableCellRendererComponent(JTable t, Object v, boolean selected, boolean focus, int row, int col) {
            JLabel label = (JLabel) super.getTableCellRendererComponent(t, v, selected, focus, row, col);
            label.setHorizontalAlignment(SwingConstants.CENTER);
            label.setFont(new Font("SansSerif", Font.BOLD, 11));
            if ("Available".equals(v)) { label.setForeground(new Color(28, 132, 104)); label.setText("●  Available"); }
            else { label.setForeground(new Color(190, 126, 42)); label.setText("●  Borrowed"); }
            return label;
        }
    }

    public static void main(String[] args) {
       try { UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName()); }
        catch (Exception ignored) {}
        SwingUtilities.invokeLater(() -> new LibraryApp().setVisible(true));
    }
}

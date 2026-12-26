package hostellaundrymanagementsystem;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.sql.Connection;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

public class LaundrySwingGUI extends JFrame {

    private static final Color NAVY = new Color(32, 50, 74);
    private static final Color NAVY_DARK = new Color(24, 38, 58);
    private static final Color BLUE = new Color(47, 122, 170);
    private static final Color BLUE_LIGHT = new Color(236, 244, 250);
    private static final Color SURFACE = new Color(248, 250, 252);
    private static final Color BORDER = new Color(219, 226, 233);
    private static final Color TEXT = new Color(37, 49, 63);
    private static final Color MUTED = new Color(107, 119, 131);
    private static final Color GREEN = new Color(39, 145, 89);
    private static final Color RED = new Color(190, 65, 65);

    private final List<Machine> machines = new ArrayList<>();
    private final List<Booking> bookings = new ArrayList<>();
    private final List<Payment> payments = new ArrayList<>();

    private final Student student = new Student("Ali Bin Ahmad", "U1001", "012-3456789", "pass123", "ST202601");
    private final Admin admin = new Admin("Siti Aminah", "A2001", "019-8765432", "admin123", "AD01");

    private JPanel contentCard;
    private CardLayout contentLayout;
    private JLabel dbStatus;

    public LaundrySwingGUI() {
        student.register();
        admin.register();
        machines.add(MachineFactory.createMachineByVariant("Washer", "M01", "8KG"));
        machines.add(MachineFactory.createMachineByVariant("Dryer", "M02", "8KG"));

        setTitle("Hostel Laundry Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1180, 760);
        setMinimumSize(new Dimension(960, 650));
        setLocationRelativeTo(null);

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(SURFACE);
        add(root);

        root.add(createHeader(), BorderLayout.NORTH);

        contentLayout = new CardLayout();
        contentCard = new JPanel(contentLayout);
        contentCard.setBackground(SURFACE);
        contentCard.setBorder(new EmptyBorder(24, 24, 24, 24));
        contentCard.add(createLoginPanel(), "login");
        root.add(contentCard, BorderLayout.CENTER);

        SwingUtilities.invokeLater(this::checkDatabaseConnection);
    }

    private JPanel createHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(NAVY_DARK);
        header.setBorder(new EmptyBorder(14, 24, 14, 24));

        JLabel title = new JLabel("HOSTEL LAUNDRY");
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        title.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel("Management System");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        subtitle.setForeground(new Color(190, 205, 220));

        JPanel titlePanel = new JPanel();
        titlePanel.setOpaque(false);
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.add(title);
        titlePanel.add(Box.createVerticalStrut(2));
        titlePanel.add(subtitle);
        header.add(titlePanel, BorderLayout.WEST);

        dbStatus = new JLabel("DATABASE: CHECKING...");
        dbStatus.setFont(new Font("Segoe UI", Font.BOLD, 11));
        dbStatus.setForeground(new Color(255, 205, 112));
        dbStatus.setBorder(new EmptyBorder(6, 10, 6, 10));
        dbStatus.setOpaque(true);
        dbStatus.setBackground(new Color(47, 62, 79));
        header.add(dbStatus, BorderLayout.EAST);
        return header;
    }

    private JPanel createLoginPanel() {
        JPanel wrapper = new JPanel(new GridBagLayout());
        wrapper.setOpaque(false);

        JPanel card = new JPanel();
        card.setPreferredSize(new Dimension(430, 470));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER),
                new EmptyBorder(34, 40, 34, 40)));
        card.setLayout(new BorderLayout(0, 18));

        JLabel heading = new JLabel("Welcome back", SwingConstants.CENTER);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 24));
        heading.setForeground(TEXT);

        JLabel subheading = new JLabel("Sign in to continue", SwingConstants.CENTER);
        subheading.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        subheading.setForeground(MUTED);

        JPanel loginTitle = new JPanel();
        loginTitle.setOpaque(false);
        loginTitle.setLayout(new BoxLayout(loginTitle, BoxLayout.Y_AXIS));
        heading.setAlignmentX(Component.CENTER_ALIGNMENT);
        subheading.setAlignmentX(Component.CENTER_ALIGNMENT);
        loginTitle.add(heading);
        loginTitle.add(Box.createVerticalStrut(6));
        loginTitle.add(subheading);
        card.add(loginTitle, BorderLayout.NORTH);

        JTabbedPane roleTabs = new JTabbedPane();
        roleTabs.setFont(new Font("Segoe UI", Font.BOLD, 13));

        JTextField studentId = createTextField();
        JPasswordField studentPassword = createPasswordField();
        JPanel studentForm = createLoginForm(studentId, studentPassword,
                "U1001", "pass123", "Student Login", () -> {
                    if (student.login(studentId.getText().trim(), new String(studentPassword.getPassword()))) {
                        showStudentDashboard();
                    } else {
                        showError("Invalid student ID or password.");
                    }
                });
        roleTabs.addTab("Student", studentForm);

        JTextField adminId = createTextField();
        JPasswordField adminPassword = createPasswordField();
        JPanel adminForm = createLoginForm(adminId, adminPassword,
                "A2001", "admin123", "Admin Login", () -> {
                    if (admin.login(adminId.getText().trim(), new String(adminPassword.getPassword()))) {
                        showAdminDashboard();
                    } else {
                        showError("Invalid admin ID or password.");
                    }
                });
        roleTabs.addTab("Admin", adminForm);
        card.add(roleTabs, BorderLayout.CENTER);

        wrapper.add(card);
        return wrapper;
    }

    private JPanel createLoginForm(JTextField id, JPasswordField password, String demoId,
                                   String demoPassword, String buttonText, Runnable loginAction) {
        JPanel form = new JPanel(new GridBagLayout());
        form.setOpaque(true);
        form.setBackground(Color.WHITE);
        form.setBorder(new EmptyBorder(20, 8, 8, 8));
        GridBagConstraints gc = new GridBagConstraints();
        gc.gridx = 0;
        gc.weightx = 1;
        gc.fill = GridBagConstraints.HORIZONTAL;

        gc.gridy = 0;
        form.add(createFieldLabel("USER ID"), gc);
        gc.gridy = 1;
        gc.insets = new Insets(6, 0, 16, 0);
        form.add(id, gc);

        gc.gridy = 2;
        gc.insets = new Insets(0, 0, 0, 0);
        form.add(createFieldLabel("PASSWORD"), gc);
        gc.gridy = 3;
        gc.insets = new Insets(6, 0, 12, 0);
        form.add(password, gc);

        JButton login = createButton(buttonText, BLUE);
        gc.gridy = 4;
        gc.insets = new Insets(4, 0, 8, 0);
        form.add(login, gc);

        JLabel demo = new JLabel("Demo: " + demoId + " / " + demoPassword);
        demo.setHorizontalAlignment(SwingConstants.CENTER);
        demo.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        demo.setForeground(MUTED);
        gc.gridy = 5;
        gc.insets = new Insets(4, 0, 0, 0);
        form.add(demo, gc);

        login.addActionListener(e -> loginAction.run());
        return form;
    }

    private JLabel createFieldLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 11));
        label.setForeground(MUTED);
        return label;
    }

    private JTextField createTextField() {
        JTextField field = new JTextField();
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setPreferredSize(new Dimension(300, 40));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER), new EmptyBorder(8, 10, 8, 10)));
        return field;
    }

    private JPasswordField createPasswordField() {
        JPasswordField field = new JPasswordField();
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setPreferredSize(new Dimension(300, 40));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER), new EmptyBorder(8, 10, 10, 10)));
        return field;
    }

    private JButton createButton(String text, Color background) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.setForeground(Color.WHITE);
        button.setBackground(background);
        button.setOpaque(true);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(140, 40));
        return button;
    }

    private void showStudentDashboard() {
        JPanel dashboard = new JPanel(new BorderLayout(0, 16));
        dashboard.setOpaque(false);

        JPanel top = createDashboardTop("Student Dashboard", student.getFullName(), "Student", this::showLogin);
        dashboard.add(top, BorderLayout.NORTH);

        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(new Font("Segoe UI", Font.BOLD, 13));
        tabs.addTab("Machines", createStudentMachinePanel(tabs));
        tabs.addTab("My Bookings", createStudentBookingsPanel());
        tabs.addTab("Payment", createStudentPaymentPanel());
        dashboard.add(tabs, BorderLayout.CENTER);

        contentCard.add(dashboard, "student");
        contentLayout.show(contentCard, "student");
    }

    private JPanel createStudentMachinePanel(JTabbedPane tabs) {
        JPanel panel = createContentPanel();

        JTable table = createTable(new String[]{"Machine ID", "Type", "Capacity", "Price", "Status", "Duration"});
        refreshMachineTable(table);
        JScrollPane scroll = styledScroll(table);

        JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        controls.setOpaque(false);

        JTextField dateField = new JTextField() {
            @Override
            protected void paintComponent(Graphics graphics) {
                super.paintComponent(graphics);
                if (getText().isEmpty() && !isFocusOwner()) {
                    Graphics2D g2 = (Graphics2D) graphics.create();
                    g2.setColor(MUTED);
                    g2.setFont(getFont());
                    Insets insets = getInsets();
                    g2.drawString("yyyy-mm-dd", insets.left + 2,
                            getHeight() / 2 + g2.getFontMetrics().getAscent() / 2 - 2);
                    g2.dispose();
                }
            }
        };
        dateField.setColumns(10);
        dateField.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        dateField.setToolTipText("Date format: yyyy-mm-dd");

        JComboBox<String> timeField = new JComboBox<>(new String[]{"08:00 AM", "10:00 AM", "12:00 PM", "02:00 PM", "04:00 PM", "06:00 PM", "08:00 PM"});

        controls.add(createSmallLabel("Date"));
        controls.add(dateField);
        controls.add(createSmallLabel("Time"));
        controls.add(timeField);

        JButton refresh = createButton("Refresh", BLUE);
        refresh.setPreferredSize(new Dimension(110, 36));
        JButton book = createButton("Book Selected", GREEN);
        book.setPreferredSize(new Dimension(150, 36));
        controls.add(refresh);
        controls.add(book);

        refresh.addActionListener(e -> refreshMachineTable(table));
        book.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) {
                showError("Select a machine from the table first.");
                return;
            }
            String id = table.getValueAt(row, 0).toString();
            Machine machine = findMachine(id);
            if (machine == null || machine.getStatus() != MachineStatus.AVAILABLE) {
                showError("This machine is not available.");
                return;
            }

            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
            dateFormat.setLenient(false);
            String date;
            try {
                date = dateFormat.format(dateFormat.parse(dateField.getText().trim()));
            } catch (java.text.ParseException ex) {
                showError("Enter a valid date in yyyy-mm-dd format.");
                dateField.requestFocusInWindow();
                return;
            }
            String time = timeField.getSelectedItem().toString();
            Booking booking = student.makeBooking(machine, date + " " + time);
            if (booking != null) {
                bookings.add(booking);
                refreshMachineTable(table);
                showInfo("Booking created: " + booking.getBookingID());
                tabs.setSelectedIndex(1);
            }
        });

        panel.add(controls, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);
        return panel;
    }

    private JPanel createStudentBookingsPanel() {
        JPanel panel = createContentPanel();
        JTable table = createTable(new String[]{"Booking ID", "Student", "Machine", "Date", "Time", "Status", "Payment"});
        refreshBookingTable(table);

        JPanel top = new JPanel(new BorderLayout());
        top.setOpaque(false);
        top.add(createSectionTitle("My Booking History"), BorderLayout.WEST);

        JButton refresh = createButton("Refresh", BLUE);
        refresh.setPreferredSize(new Dimension(110, 36));
        refresh.addActionListener(e -> refreshBookingTable(table));
        top.add(refresh, BorderLayout.EAST);

        panel.add(top, BorderLayout.NORTH);
        panel.add(styledScroll(table), BorderLayout.CENTER);
        return panel;
    }

    private JPanel createStudentPaymentPanel() {
        JPanel panel = createContentPanel();
        JTable table = createTable(new String[]{"Booking ID", "Machine", "Amount", "Payment Status"});
        refreshPaymentSelectionTable(table);

        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        top.setOpaque(false);
        top.add(createSmallLabel("Payment Method"));
        JComboBox<String> method = new JComboBox<>(new String[]{"E-Wallet", "Card", "Cash"});
        top.add(method);

        JButton pay = createButton("Pay Booking", GREEN);
        pay.setPreferredSize(new Dimension(140, 36));
        JButton refresh = createButton("Refresh", BLUE);
        refresh.setPreferredSize(new Dimension(110, 36));
        top.add(pay);
        top.add(refresh);

        refresh.addActionListener(e -> refreshPaymentSelectionTable(table));
        pay.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) {
                showError("Select an unpaid booking first.");
                return;
            }
            Booking booking = findBooking(table.getValueAt(row, 0).toString());
            if (booking == null) return;
            if (booking.isPaid()) {
                showInfo("This booking has already been paid.");
                return;
            }
            Payment payment = student.makePayment(booking);
            if (payment != null) {
                payment.setPaymentMethod(method.getSelectedItem().toString());
                payments.add(payment);
                refreshPaymentSelectionTable(table);
                showPaymentReceipt(payment);
            }
        });

        panel.add(top, BorderLayout.NORTH);
        panel.add(styledScroll(table), BorderLayout.CENTER);
        return panel;
    }

    private void showAdminDashboard() {
        JPanel dashboard = new JPanel(new BorderLayout(0, 16));
        dashboard.setOpaque(false);
        dashboard.add(createDashboardTop("Admin Dashboard", admin.getFullName(), "Administrator", this::showLogin), BorderLayout.NORTH);

        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(new Font("Segoe UI", Font.BOLD, 13));
        tabs.addTab("Machines", createAdminMachinePanel());
        tabs.addTab("Bookings", createAdminBookingPanel());
        tabs.addTab("Payments", createAdminPaymentPanel());
        dashboard.add(tabs, BorderLayout.CENTER);

        contentCard.add(dashboard, "admin");
        contentLayout.show(contentCard, "admin");
    }

    private JPanel createAdminMachinePanel() {
        JPanel panel = createContentPanel();
        JTable table = createTable(new String[]{"Machine ID", "Type", "Capacity", "Price", "Status", "Duration"});
        refreshMachineTable(table);

        JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        controls.setOpaque(false);
        JComboBox<String> type = new JComboBox<>(new String[]{"Washer", "Dryer"});
        JComboBox<String> variant = new JComboBox<>(new String[]{"8KG", "12KG", "16KG"});
        JComboBox<String> status = new JComboBox<>(new String[]{"Available", "Booked", "In Use", "Maintenance"});

        controls.add(createSmallLabel("Type"));
        controls.add(type);
        controls.add(createSmallLabel("Variant"));
        controls.add(variant);

        JButton add = createButton("Add Machine", GREEN);
        add.setPreferredSize(new Dimension(130, 36));
        controls.add(add);
        controls.add(Box.createHorizontalStrut(18));
        controls.add(createSmallLabel("Set Status"));
        controls.add(status);

        JButton updateStatus = createButton("Update", BLUE);
        updateStatus.setPreferredSize(new Dimension(100, 36));
        controls.add(updateStatus);

        add.addActionListener(e -> {
            String id = generateNextMachineId();
            Machine machine = MachineFactory.createMachineByVariant(type.getSelectedItem().toString(), id, variant.getSelectedItem().toString());
            admin.addMachine(machine, machines);
            refreshMachineTable(table);
            showInfo("Machine " + id + " added successfully.");
        });

        updateStatus.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) {
                showError("Select a machine first.");
                return;
            }
            Machine machine = findMachine(table.getValueAt(row, 0).toString());
            if (machine != null) {
                admin.updateMachineStatus(machine, status.getSelectedItem().toString());
                refreshMachineTable(table);
            }
        });

        panel.add(controls, BorderLayout.NORTH);
        panel.add(styledScroll(table), BorderLayout.CENTER);
        return panel;
    }

    private JPanel createAdminBookingPanel() {
        JPanel panel = createContentPanel();
        JTable table = createTable(new String[]{"Booking ID", "Student", "Machine", "Date", "Time", "Status", "Payment"});
        refreshBookingTable(table);
        JButton refresh = createButton("Refresh", BLUE);
        refresh.setPreferredSize(new Dimension(110, 36));
        refresh.addActionListener(e -> refreshBookingTable(table));
        JPanel top = new JPanel(new BorderLayout());
        top.setOpaque(false);
        top.add(createSectionTitle("All Bookings"), BorderLayout.WEST);
        top.add(refresh, BorderLayout.EAST);
        panel.add(top, BorderLayout.NORTH);
        panel.add(styledScroll(table), BorderLayout.CENTER);
        return panel;
    }

    private JPanel createAdminPaymentPanel() {
        JPanel panel = createContentPanel();
        JTable table = createTable(new String[]{"Payment ID", "Booking", "Amount", "Method", "Status"});
        refreshPaymentTable(table);
        JButton refresh = createButton("Refresh", BLUE);
        refresh.setPreferredSize(new Dimension(110, 36));
        refresh.addActionListener(e -> refreshPaymentTable(table));
        JPanel top = new JPanel(new BorderLayout());
        top.setOpaque(false);
        top.add(createSectionTitle("Payment Records"), BorderLayout.WEST);
        top.add(refresh, BorderLayout.EAST);
        panel.add(top, BorderLayout.NORTH);
        panel.add(styledScroll(table), BorderLayout.CENTER);
        return panel;
    }

    private JPanel createDashboardTop(String titleText, String name, String role, Runnable logout) {
        JPanel top = new JPanel(new BorderLayout());
        top.setOpaque(false);

        JPanel title = new JPanel();
        title.setOpaque(false);
        title.setLayout(new BoxLayout(title, BoxLayout.Y_AXIS));
        JLabel heading = new JLabel(titleText);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 22));
        heading.setForeground(TEXT);
        JLabel welcome = new JLabel(role + "  |  " + name);
        welcome.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        welcome.setForeground(MUTED);
        title.add(heading);
        title.add(welcome);
        top.add(title, BorderLayout.WEST);

        JButton logoutButton = createButton("Log Out", RED);
        logoutButton.setPreferredSize(new Dimension(100, 38));
        logoutButton.addActionListener(e -> logout.run());
        top.add(logoutButton, BorderLayout.EAST);
        return top;
    }

    private JPanel createContentPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(Color.WHITE);
        panel.setBorder(new EmptyBorder(14, 14, 14, 14));
        return panel;
    }

    private JLabel createSectionTitle(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 16));
        label.setForeground(TEXT);
        return label;
    }

    private JLabel createSmallLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 12));
        label.setForeground(MUTED);
        return label;
    }

    private JTable createTable(String[] columns) {
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable table = new JTable(model);
        table.setRowHeight(38);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setSelectionBackground(BLUE_LIGHT);
        table.setSelectionForeground(TEXT);
        table.setGridColor(new Color(234, 238, 242));
        table.setShowVerticalLines(false);

        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 12));
        header.setForeground(TEXT);
        header.setBackground(new Color(238, 243, 247));
        header.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, BORDER));
        header.setPreferredSize(new Dimension(header.getPreferredSize().width, 40));

        DefaultTableCellRenderer center = new DefaultTableCellRenderer();
        center.setHorizontalAlignment(SwingConstants.CENTER);
        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(center);
        }
        return table;
    }

    private JScrollPane styledScroll(JTable table) {
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createLineBorder(BORDER));
        scroll.getViewport().setBackground(Color.WHITE);
        return scroll;
    }

    private void refreshMachineTable(JTable table) {
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        model.setRowCount(0);
        for (Machine machine : machines) {
            String capacity = "-";
            String duration = "-";
            if (machine instanceof WashingMachine) {
                WashingMachine washer = (WashingMachine) machine;
                capacity = washer.getCapacity() + " kg";
                duration = washer.getWashDuration() + " mins";
            } else if (machine instanceof Dryer) {
                Dryer dryer = (Dryer) machine;
                capacity = dryer.getCapacity() + " kg";
                duration = dryer.getDryDuration() + " mins";
            }
            model.addRow(new Object[]{machine.getMachineID(), machine.getMachineType(), capacity,
                    "RM " + String.format("%.2f", machine.getPricePerCycle()), machine.getStatus(), duration});
        }
    }

    private void refreshBookingTable(JTable table) {
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        model.setRowCount(0);
        for (Booking booking : bookings) {
            model.addRow(new Object[]{booking.getBookingID(), booking.getStudent().getFullName(),
                    booking.getMachine().getMachineID(), booking.getDate(), booking.getTimeSlot(),
                    booking.getBookingStatus(), booking.isPaid() ? "Paid" : "Unpaid"});
        }
    }

    private void refreshPaymentSelectionTable(JTable table) {
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        model.setRowCount(0);
        for (Booking booking : bookings) {
            if (booking.getStudent() == student) {
                model.addRow(new Object[]{booking.getBookingID(), booking.getMachine().getMachineID(),
                        "RM " + String.format("%.2f", booking.getMachine().getPricePerCycle()),
                        booking.isPaid() ? "Paid" : "Unpaid"});
            }
        }
    }

    private void refreshPaymentTable(JTable table) {
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        model.setRowCount(0);
        for (Payment payment : payments) {
            model.addRow(new Object[]{payment.getPaymentID(),
                    payment.getBooking() != null ? payment.getBooking().getBookingID() : "-",
                    "RM " + String.format("%.2f", payment.getAmount()),
                    payment.getPaymentMethod(), payment.getPaymentStatus()});
        }
    }

    private Machine findMachine(String id) {
        for (Machine machine : machines) {
            if (machine.getMachineID().equalsIgnoreCase(id)) return machine;
        }
        return null;
    }

    private Booking findBooking(String id) {
        for (Booking booking : bookings) {
            if (booking.getBookingID().equalsIgnoreCase(id)) return booking;
        }
        return null;
    }

    private String generateNextMachineId() {
        int next = machines.size() + 1;
        while (findMachine(String.format("M%02d", next)) != null) next++;
        return String.format("M%02d", next);
    }

    private void showLogin() {
        contentLayout.show(contentCard, "login");
    }

    private void checkDatabaseConnection() {
        new SwingWorker<Boolean, Void>() {
            @Override
            protected Boolean doInBackground() {
                try (Connection connection = Database.getConnection()) {
                    return connection.isValid(3);
                } catch (Exception ex) {
                    return false;
                }
            }

            @Override
            protected void done() {
                try {
                    boolean connected = get();
                    dbStatus.setText(connected ? "DATABASE: CONNECTED" : "DATABASE: OFFLINE");
                    dbStatus.setForeground(connected ? new Color(128, 218, 169) : new Color(255, 150, 150));
                } catch (Exception ex) {
                    dbStatus.setText("DATABASE: OFFLINE");
                    dbStatus.setForeground(new Color(255, 150, 150));
                }
            }
        }.execute();
    }

    private void showPaymentReceipt(Payment payment) {
        JTextArea receipt = new JTextArea();
        receipt.setEditable(false);
        receipt.setFont(new Font("Monospaced", Font.PLAIN, 13));
        receipt.setText("PAYMENT RECEIPT\n"
                + "------------------------------\n"
                + "Payment ID : " + payment.getPaymentID() + "\n"
                + "Booking ID : " + (payment.getBooking() != null ? payment.getBooking().getBookingID() : "-") + "\n"
                + "Amount     : RM " + String.format("%.2f", payment.getAmount()) + "\n"
                + "Method     : " + payment.getPaymentMethod() + "\n"
                + "Status     : " + payment.getPaymentStatus());
        JOptionPane.showMessageDialog(this, receipt, "Payment Successful", JOptionPane.INFORMATION_MESSAGE);
    }

    private void showInfo(String message) {
        JOptionPane.showMessageDialog(this, message, "Information", JOptionPane.INFORMATION_MESSAGE);
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Please Check", JOptionPane.WARNING_MESSAGE);
    }
}

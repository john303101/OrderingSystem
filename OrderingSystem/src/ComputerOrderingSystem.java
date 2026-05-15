import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;
import java.net.*;
import java.util.HashMap;

public class ComputerOrderingSystem extends JFrame {

    // Customer Fields
    JTextField txtLastName, txtFirstName, txtPhone, txtEmail;
    JTextArea txtAddress;

    // Table
    JTable table;
    DefaultTableModel model;

    // Labels
    JLabel lblTotalAmount;
    JLabel lblTotalItems;

    // Product Data
    HashMap<String, Integer> prices = new HashMap<>();
    HashMap<String, Integer> stock = new HashMap<>();

    public ComputerOrderingSystem() {

        initializeProducts();

        setTitle("Computer Parts Ordering System");
        setSize(1600, 900);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        getContentPane().setBackground(new Color(235, 240, 245));
        setLayout(new BorderLayout(10,10));

        // Main Panels
        JPanel leftPanel = createCustomerPanel();
        JPanel centerPanel = createOrderPanel();
        JScrollPane rightPanel = createProductPanel();
        JPanel footerPanel = createFooterPanel();

        add(leftPanel, BorderLayout.WEST);
        add(centerPanel, BorderLayout.CENTER);
        add(rightPanel, BorderLayout.EAST);
        add(footerPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    // =====================================================
    // PRODUCT DATA
    // =====================================================

    private void initializeProducts() {

        addProduct("Mouse (Wired)", 100, 20);
        addProduct("Mouse (Wireless)", 200, 15);
        addProduct("Mechanical Keyboard", 1200, 10);
        addProduct("Gaming Monitor", 8500, 8);
        addProduct("Headset", 900, 12);
        addProduct("Webcam", 1500, 10);
        addProduct("SSD 512GB", 3000, 7);
        addProduct("RAM 16GB", 3500, 9);
        addProduct("Graphics Card", 18000, 5);
        addProduct("Power Supply", 4500, 8);
    }

    private void addProduct(String name, int price, int qty) {

        prices.put(name, price);
        stock.put(name, qty);
    }

    // =====================================================
    // CUSTOMER PANEL
    // =====================================================

    private JPanel createCustomerPanel() {

        JPanel panel = new JPanel();
        panel.setPreferredSize(new Dimension(360, 900));
        panel.setBackground(new Color(10, 40, 95));
        panel.setLayout(new BorderLayout());

        panel.setBorder(new EmptyBorder(20,20,20,20));

        // Top
        JPanel topPanel = new JPanel();
        topPanel.setBackground(new Color(10, 40, 95));
        topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("CUSTOMER INFORMATION");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));

        topPanel.add(title);
        topPanel.add(Box.createVerticalStrut(30));

        txtLastName = createTextField();
        txtFirstName = createTextField();
        txtPhone = createTextField();
        txtEmail = createTextField();

        txtAddress = new JTextArea(4,20);
        txtAddress.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        txtAddress.setBorder(new EmptyBorder(10,10,10,10));

        addField(topPanel, "Last Name", txtLastName);
        addField(topPanel, "First Name", txtFirstName);
        addField(topPanel, "Phone Number", txtPhone);
        addField(topPanel, "Email", txtEmail);

        JLabel lblAddress = createWhiteLabel("Address");
        topPanel.add(lblAddress);
        topPanel.add(Box.createVerticalStrut(5));
        topPanel.add(new JScrollPane(txtAddress));

        panel.add(topPanel, BorderLayout.NORTH);

        return panel;
    }

    // =====================================================
    // ORDER PANEL
    // =====================================================

    private JPanel createOrderPanel() {

        JPanel panel = new JPanel(new BorderLayout(15,15));
        panel.setBackground(Color.WHITE);

        panel.setBorder(new CompoundBorder(
                new EmptyBorder(20,20,20,20),
                new LineBorder(new Color(220,220,220),1,true)
        ));

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(40,70,220));
        header.setBorder(new EmptyBorder(20,20,20,20));

        JLabel title = new JLabel("ORDER DETAILS");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 30));

        JLabel subtitle = new JLabel("Review your selected items");
        subtitle.setForeground(Color.WHITE);
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 16));

        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(new Color(40,70,220));
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));

        titlePanel.add(title);
        titlePanel.add(subtitle);

        header.add(titlePanel, BorderLayout.WEST);

        // Table
        model = new DefaultTableModel();

        model.addColumn("PRODUCT");
        model.addColumn("QTY");
        model.addColumn("PRICE");
        model.addColumn("SUBTOTAL");

        table = new JTable(model);

        table.setRowHeight(35);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 15));

        table.getTableHeader().setBackground(new Color(10,40,95));
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));

        JScrollPane tableScroll = new JScrollPane(table);

        // Bottom
        JPanel bottomPanel = new JPanel(new BorderLayout(20,20));
        bottomPanel.setBackground(Color.WHITE);

        JPanel totalPanel = new JPanel();
        totalPanel.setBackground(new Color(240,245,255));
        totalPanel.setBorder(new LineBorder(new Color(180,200,255),1,true));

        totalPanel.setPreferredSize(new Dimension(250,90));

        lblTotalAmount = new JLabel("₱0");
        lblTotalAmount.setFont(new Font("Segoe UI", Font.BOLD, 36));
        lblTotalAmount.setForeground(new Color(0,100,255));

        JLabel totalText = new JLabel("TOTAL AMOUNT");
        totalText.setFont(new Font("Segoe UI", Font.BOLD, 16));

        totalPanel.add(totalText);
        totalPanel.add(lblTotalAmount);

        JButton btnSend = new JButton("SEND TO SERVER");
        btnSend.setBackground(new Color(0,170,90));
        btnSend.setForeground(Color.WHITE);
        btnSend.setFont(new Font("Segoe UI", Font.BOLD, 20));
        btnSend.setFocusPainted(false);

        btnSend.addActionListener(e -> sendToServer());

        bottomPanel.add(totalPanel, BorderLayout.WEST);
        bottomPanel.add(btnSend, BorderLayout.CENTER);

        panel.add(header, BorderLayout.NORTH);
        panel.add(tableScroll, BorderLayout.CENTER);
        panel.add(bottomPanel, BorderLayout.SOUTH);

        return panel;
    }

    // =====================================================
    // PRODUCT PANEL
    // =====================================================

    
    private JScrollPane createProductPanel() {

    JPanel container = new JPanel();
    container.setBackground(new Color(240,245,240));
    container.setLayout(new BoxLayout(container, BoxLayout.Y_AXIS));

    container.setBorder(new EmptyBorder(20,20,20,20));

    // Header
    JPanel header = new JPanel();
    header.setBackground(new Color(0,150,80));
    header.setMaximumSize(new Dimension(450,80));

    JLabel title = new JLabel("PRODUCT LIST");
    title.setForeground(Color.WHITE);
    title.setFont(new Font("Segoe UI", Font.BOLD, 28));

    header.add(title);

    container.add(header);
    container.add(Box.createVerticalStrut(20));

    // PRODUCTS
    for(String product : prices.keySet()) {

        JPanel card = new JPanel();
        card.setBackground(Color.WHITE);
        card.setMaximumSize(new Dimension(420,170));

        card.setBorder(new CompoundBorder(
                new EmptyBorder(10,10,10,10),
                new LineBorder(new Color(200,220,200),1,true)
        ));

        card.setLayout(new BorderLayout(10,10));

        String imagePath = "background.png";

        if(product.equals("Mouse (Wired)")) {
            imagePath = "wiredmouse.png";
        }
        else if(product.equals("Mouse (Wireless)")) {
            imagePath = "wirelessmouse.png";
        }
        else if(product.equals("Mechanical Keyboard")) {
            imagePath = "keyboard.png";
        }
        else if(product.equals("Gaming Monitor")) {
            imagePath = "monitor.png";
        }
        else if(product.equals("Headset")) {
            imagePath = "headset.png";
        }
        else if(product.equals("Webcam")) {
            imagePath = "webcam.png";
        }
        else if(product.equals("SSD 512GB")) {
            imagePath = "ssd.png";
        }
        else if(product.equals("RAM 16GB")) {
            imagePath = "ram.png";
        }
        else if(product.equals("Graphics Card")) {
            imagePath = "gpu.png";
        }
        else if(product.equals("Power Supply")) {
            imagePath = "powersupply.png";
        }

        JLabel imageLabel;

        try {

            ImageIcon icon = new ImageIcon(imagePath);

            Image img = icon.getImage().getScaledInstance(
                    90,
                    90,
                    Image.SCALE_SMOOTH
            );

            imageLabel = new JLabel(new ImageIcon(img));

        } catch (Exception e) {

            imageLabel = new JLabel("No Image");
        }

        // =============================
        // PRODUCT DETAILS
        // =============================

        JPanel detailsPanel = new JPanel();
        detailsPanel.setBackground(Color.WHITE);

        detailsPanel.setLayout(new BoxLayout(
                detailsPanel,
                BoxLayout.Y_AXIS
        ));

        JLabel lblName = new JLabel(product);
        lblName.setFont(new Font("Segoe UI", Font.BOLD, 18));

        JLabel lblPrice = new JLabel(
                "Price: ₱" + prices.get(product)
        );

        lblPrice.setFont(new Font("Segoe UI", Font.PLAIN, 15));

        JLabel lblStock = new JLabel(
                "QTY Onhand: " + stock.get(product)
        );

        lblStock.setForeground(new Color(0,140,70));
        lblStock.setFont(new Font("Segoe UI", Font.BOLD, 15));

        JPanel qtyPanel = new JPanel(new FlowLayout(
                FlowLayout.LEFT
        ));

        qtyPanel.setBackground(Color.WHITE);

        JLabel lblQty = new JLabel("Quantity:");

        JSpinner spinner = new JSpinner(
                new SpinnerNumberModel(1,1,100,1)
        );

        qtyPanel.add(lblQty);
        qtyPanel.add(spinner);

        JButton btnAdd = new JButton("Add Order");

        btnAdd.setBackground(new Color(0,170,90));
        btnAdd.setForeground(Color.WHITE);
        btnAdd.setFont(new Font("Segoe UI", Font.BOLD, 14));

        btnAdd.addActionListener(e -> {

            int qty = (int) spinner.getValue();
            int available = stock.get(product);

            if(qty > available) {

                JOptionPane.showMessageDialog(
                        this,
                        "Not enough stock!"
                );

            } else {

                int price = prices.get(product);
                int subtotal = qty * price;

                model.addRow(new Object[] {
                        product,
                        qty,
                        price,
                        subtotal
                });

                stock.put(product, available - qty);

                lblStock.setText(
                        "QTY Onhand: " + stock.get(product)
                );

                computeTotal();

                JOptionPane.showMessageDialog(
                        this,
                        product + " added successfully!"
                );
            }
        });

        detailsPanel.add(lblName);
        detailsPanel.add(Box.createVerticalStrut(5));
        detailsPanel.add(lblPrice);
        detailsPanel.add(Box.createVerticalStrut(5));
        detailsPanel.add(lblStock);
        detailsPanel.add(Box.createVerticalStrut(10));
        detailsPanel.add(qtyPanel);
        detailsPanel.add(Box.createVerticalStrut(5));
        detailsPanel.add(btnAdd);

        // =============================
        // ADD TO CARD
        // =============================

        card.add(imageLabel, BorderLayout.WEST);
        card.add(detailsPanel, BorderLayout.CENTER);

        container.add(card);
        container.add(Box.createVerticalStrut(15));
    }

    JScrollPane scrollPane = new JScrollPane(container);

    scrollPane.setPreferredSize(new Dimension(480,900));

    return scrollPane;
}

    // =====================================================
    // FOOTER PANEL
    // =====================================================

    private JPanel createFooterPanel() {

        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT,40,10));

        panel.setBackground(new Color(10,40,95));

        JLabel welcome = new JLabel(
                "Welcome! Please fill in your information and select products.");

        welcome.setForeground(Color.WHITE);
        welcome.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        lblTotalItems = new JLabel("Total Items: 0");
        lblTotalItems.setForeground(Color.WHITE);
        lblTotalItems.setFont(new Font("Segoe UI", Font.BOLD, 14));

        panel.add(welcome);
        panel.add(lblTotalItems);

        return panel;
    }

    // =====================================================
    // COMPUTE TOTAL
    // =====================================================

    private void computeTotal() {

        int total = 0;
        int items = 0;

        for(int i=0; i<model.getRowCount(); i++) {

            total += Integer.parseInt(
                    model.getValueAt(i,3).toString());

            items += Integer.parseInt(
                    model.getValueAt(i,1).toString());
        }

        lblTotalAmount.setText("₱" + total);
        lblTotalItems.setText("Total Items: " + items);
    }

    // =====================================================
    // SEND TO SERVER
    // =====================================================

    private void sendToServer() {

    if(txtLastName.getText().isEmpty() ||
            txtFirstName.getText().isEmpty()) {

        JOptionPane.showMessageDialog(this,
                "Please fill in customer information.");
        return;
    }

    try {

        Socket socket = new Socket("localhost", 5000);

        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

        // Build order message
        StringBuilder order = new StringBuilder();

        order.append("CUSTOMER:\n");
        order.append(txtLastName.getText()).append(", ")
                .append(txtFirstName.getText()).append("\n");
        order.append(txtPhone.getText()).append("\n");
        order.append(txtEmail.getText()).append("\n\n");

        order.append("ORDERS:\n");

        for(int i = 0; i < model.getRowCount(); i++) {

            order.append(
                    model.getValueAt(i,0) + " | Qty: " +
                    model.getValueAt(i,1) + " | Price: " +
                    model.getValueAt(i,2) + "\n"
            );
        }

        out.println(order.toString());

        socket.close();

        JOptionPane.showMessageDialog(this,
                "Order successfully sent to server!");

    } catch (Exception e) {

        JOptionPane.showMessageDialog(this,
                "Server not connected!\n" + e.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE);
    }
}

    // =====================================================
    // HELPERS
    // =====================================================

    private JTextField createTextField() {

        JTextField field = new JTextField();

        field.setMaximumSize(new Dimension(300,45));

        field.setFont(new Font("Segoe UI", Font.PLAIN, 15));

        field.setBorder(new CompoundBorder(
                new LineBorder(new Color(220,220,220),1,true),
                new EmptyBorder(10,10,10,10)
        ));

        return field;
    }

    private JLabel createWhiteLabel(String text) {

        JLabel label = new JLabel(text);

        label.setForeground(Color.WHITE);
        label.setFont(new Font("Segoe UI", Font.BOLD, 16));

        return label;
    }

    private void addField(JPanel panel,
                          String labelText,
                          JTextField field) {

        JLabel label = createWhiteLabel(labelText);

        panel.add(label);
        panel.add(Box.createVerticalStrut(5));
        panel.add(field);
        panel.add(Box.createVerticalStrut(20));
    }

    // =====================================================
    // MAIN
    // =====================================================

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new ComputerOrderingSystem();
        });
    }
}
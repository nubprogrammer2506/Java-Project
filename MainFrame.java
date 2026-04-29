import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MainFrame extends JFrame {

    JTextField nameField, pickupField, dropField;
    JComboBox<String> driverBox;
    JCheckBox premiumCheckBox;
    JComboBox<String> paymentBox;
    JTextArea outputArea, vehicleDetailsArea;
    JButton bookButton, viewHistoryButton, vehicleInfoButton;
    JLabel bookingCountLabel;
    private List<Booking> bookings; // Collection to store bookings in memory

    public MainFrame() {
        bookings = new ArrayList<>(); // Initialize bookings list
        setTitle("Cab Booking System");
        setSize(500, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // Form Panel
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridBagLayout());
        formPanel.setBorder(new TitledBorder(new LineBorder(Color.GRAY, 1), "Booking Details", TitledBorder.LEFT, TitledBorder.TOP));
        formPanel.setBackground(new Color(245, 245, 245));

        // Components
        nameField = new JTextField(20);
        pickupField = new JTextField(20);
        dropField = new JTextField(20);

        String[] drivers = {"Driver A", "Driver B", "Driver C"};
        driverBox = new JComboBox<>(drivers);

        premiumCheckBox = new JCheckBox("Premium Booking (+₹100)");
        premiumCheckBox.setBackground(new Color(245, 245, 245));

        String[] payments = {"Cash", "Card"};
        paymentBox = new JComboBox<>(payments);

        bookButton = new JButton("Book Ride");
        bookButton.setFont(new Font("Arial", Font.BOLD, 14));
        bookButton.setBackground(new Color(76, 175, 80));
        bookButton.setForeground(Color.WHITE);
        bookButton.setFocusPainted(false);

        viewHistoryButton = new JButton("View History");
        viewHistoryButton.setFont(new Font("Arial", Font.BOLD, 12));
        viewHistoryButton.setBackground(new Color(33, 150, 243));
        viewHistoryButton.setForeground(Color.WHITE);
        viewHistoryButton.setFocusPainted(false);

        vehicleInfoButton = new JButton("Vehicle Info");
        vehicleInfoButton.setFont(new Font("Arial", Font.BOLD, 12));
        vehicleInfoButton.setBackground(new Color(255, 152, 0));
        vehicleInfoButton.setForeground(Color.WHITE);
        vehicleInfoButton.setFocusPainted(false);

        outputArea = new JTextArea(10, 40);
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Arial", Font.PLAIN, 12));
        outputArea.setBorder(new LineBorder(Color.GRAY, 1));

        vehicleDetailsArea = new JTextArea(4, 40);
        vehicleDetailsArea.setEditable(false);
        vehicleDetailsArea.setFont(new Font("Arial", Font.PLAIN, 11));
        vehicleDetailsArea.setBackground(new Color(248, 248, 248));
        vehicleDetailsArea.setBorder(new TitledBorder(new LineBorder(Color.BLUE, 1), "Selected Vehicle Details", TitledBorder.LEFT, TitledBorder.TOP));

        // Add components to form panel using GridBagLayout
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Name:"), gbc);

        gbc.gridx = 1;
        formPanel.add(nameField, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Pickup Location:"), gbc);

        gbc.gridx = 1;
        formPanel.add(pickupField, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(new JLabel("Drop Location:"), gbc);

        gbc.gridx = 1;
        formPanel.add(dropField, gbc);

        gbc.gridx = 0; gbc.gridy = 3;
        formPanel.add(new JLabel("Select Driver:"), gbc);

        gbc.gridx = 1;
        formPanel.add(driverBox, gbc);

        gbc.gridx = 0; gbc.gridy = 4;
        formPanel.add(new JLabel("Premium:"), gbc);

        gbc.gridx = 1;
        formPanel.add(premiumCheckBox, gbc);

        gbc.gridx = 0; gbc.gridy = 5;
        formPanel.add(new JLabel("Payment:"), gbc);

        gbc.gridx = 1;
        formPanel.add(paymentBox, gbc);

        gbc.gridx = 0; gbc.gridy = 6;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(245, 245, 245));
        buttonPanel.add(bookButton);
        buttonPanel.add(viewHistoryButton);
        buttonPanel.add(vehicleInfoButton);
        formPanel.add(buttonPanel, gbc);

        gbc.gridx = 0; gbc.gridy = 7;
        gbc.gridwidth = 2;
        int bookingCount = DatabaseConnection.getBookingCount();
        if (bookingCount >= 0) {
            bookingCountLabel = new JLabel("Total Bookings: " + bookingCount);
        } else {
            bookingCountLabel = new JLabel("Total Bookings: 0 (Database not connected)");
        }
        bookingCountLabel.setFont(new Font("Arial", Font.ITALIC, 11));
        bookingCountLabel.setForeground(new Color(100, 100, 100));
        formPanel.add(bookingCountLabel, gbc);

        // Output Panel
        JPanel outputPanel = new JPanel();
        outputPanel.setLayout(new BorderLayout());
        outputPanel.setBorder(new TitledBorder(new LineBorder(Color.GRAY, 1), "Booking Confirmation", TitledBorder.LEFT, TitledBorder.TOP));
        outputPanel.add(new JScrollPane(outputArea), BorderLayout.CENTER);

        // Vehicle Details Panel
        JPanel vehiclePanel = new JPanel();
        vehiclePanel.setLayout(new BorderLayout());
        vehiclePanel.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        vehiclePanel.add(new JScrollPane(vehicleDetailsArea), BorderLayout.CENTER);

        // Add panels to main frame
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BorderLayout());
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 5, 10));
        topPanel.add(formPanel, BorderLayout.CENTER);

        add(topPanel, BorderLayout.NORTH);
        add(vehiclePanel, BorderLayout.CENTER);
        add(new JPanel() {{
            setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));
            setLayout(new BorderLayout());
            add(outputPanel, BorderLayout.CENTER);
        }}, BorderLayout.SOUTH);

        // Button Actions
        bookButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                bookRide();
            }
        });

        viewHistoryButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                showBookingHistory();
            }
        });

        vehicleInfoButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                showVehicleInfo();
            }
        });

        // Add listener to driver selection to show vehicle details
        driverBox.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                updateVehicleDetails();
            }
        });

        setVisible(true);
    }

    // Booking logic with database integration and OOP concepts
    private void bookRide() {
        try {
            String name = nameField.getText().trim();
            String pickup = pickupField.getText().trim();
            String drop = dropField.getText().trim();
            String driver = (String) driverBox.getSelectedItem();
            boolean isPremium = premiumCheckBox.isSelected();
            String paymentType = (String) paymentBox.getSelectedItem();

            // Validation - specific exception handling
            if (name == null || name.isEmpty()) {
                throw new IllegalArgumentException("Name cannot be empty");
            }
            if (pickup == null || pickup.isEmpty()) {
                throw new IllegalArgumentException("Pickup location cannot be empty");
            }
            if (drop == null || drop.isEmpty()) {
                throw new IllegalArgumentException("Drop location cannot be empty");
            }
            if (driver == null) {
                throw new IllegalArgumentException("Driver must be selected");
            }

            double baseFare = calculateFare(pickup, drop);

            // Create booking object using inheritance and polymorphism
            Booking booking;
            if (isPremium) {
                booking = new PremiumBooking(name, pickup, drop, driver, baseFare, true);
            } else {
                booking = new Booking(name, pickup, drop, driver, baseFare);
            }

            double finalFare = booking.calculateFare();

            // Process payment using interface and polymorphism
            PaymentMethod payment;
            if ("Cash".equals(paymentType)) {
                payment = new CashPayment();
            } else {
                payment = new CardPayment("1234-5678-9012-3456", name); // Demo card
            }

            if (!payment.processPayment(finalFare)) {
                throw new RuntimeException("Payment processing failed");
            }

            finalFare += payment.getTransactionFee();

            // Save to database
            if (DatabaseConnection.saveBooking(name, pickup, drop, driver, finalFare)) {
                bookings.add(booking); // Add to in-memory collection

                outputArea.setText(
                        "✓ Booking Confirmed!\n\n" +
                        booking.getBookingDetails() + "\n" +
                        "Payment: " + payment.getPaymentType() + "\n" +
                        "Final Fare: ₹" + String.format("%.2f", finalFare) + "\n\n" +
                        "Booking saved successfully!"
                );

                // Update booking count
                bookingCountLabel.setText("Total Bookings: " + DatabaseConnection.getBookingCount());

                // Clear fields
                nameField.setText("");
                pickupField.setText("");
                dropField.setText("");
                driverBox.setSelectedIndex(0);
                premiumCheckBox.setSelected(false);
                paymentBox.setSelectedIndex(0);

                JOptionPane.showMessageDialog(this, "Booking saved successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                throw new SQLException("Failed to save booking to database");
            }

        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, "Validation Error: " + e.getMessage(), "Input Error", JOptionPane.WARNING_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Database Error: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            System.err.println("Database error in bookRide: " + e.getMessage());
        } catch (RuntimeException e) {
            JOptionPane.showMessageDialog(this, "Payment Error: " + e.getMessage(), "Payment Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Unexpected Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            System.err.println("Unexpected error in bookRide: " + e.getMessage());
        }
    }

    // Calculate fare based on location
    private double calculateFare(String pickup, String drop) {
        // Base fare
        double baseFare = 50.0;
        // Distance multiplier 
        double distanceMultiplier = 1.5;
        return baseFare + (pickup.length() + drop.length()) * distanceMultiplier;
    }

    // Show booking history in a new window
    private void showBookingHistory() {
        try {
            ResultSet rs = DatabaseConnection.getAllBookings();

            if (rs == null) {
                JOptionPane.showMessageDialog(this, "Could not fetch booking history!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Create new frame for history
            JFrame historyFrame = new JFrame("Booking History");
            historyFrame.setSize(700, 500);
            historyFrame.setLocationRelativeTo(this);

            // Create table
            String[] columns = {"ID", "Name", "Pickup", "Drop", "Driver", "Fare", "Date"};
            Object[][] data = new Object[0][7];

            int rowCount = 0;
            while (rs.next()) {
                rowCount++;
            }

            // Reset result set and populate data
            ResultSet rs2 = DatabaseConnection.getAllBookings();
            Object[][] tableData = new Object[rowCount][7];
            int index = 0;

            while (rs2.next()) {
                tableData[index][0] = rs2.getInt("id");
                tableData[index][1] = rs2.getString("name");
                tableData[index][2] = rs2.getString("pickup");
                tableData[index][3] = rs2.getString("drop_location");
                tableData[index][4] = rs2.getString("driver");
                tableData[index][5] = "₹" + rs2.getDouble("fare");
                tableData[index][6] = rs2.getString("booking_date");
                index++;
            }

            JTable table = new JTable(tableData, columns);
            table.setEnabled(false);
            table.getTableHeader().setBackground(new Color(76, 175, 80));
            table.getTableHeader().setForeground(Color.WHITE);
            table.setRowHeight(25);

            JScrollPane scrollPane = new JScrollPane(table);
            historyFrame.add(scrollPane, BorderLayout.CENTER);

            historyFrame.setVisible(true);

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error fetching history: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Show vehicle information
    private void showVehicleInfo() {
        try {
            // Create sample vehicles
            Vehicle car = new Car("Driver A", "KA-01-1234", 4, true);
            Vehicle bike = new Bike("Driver B", "KA-02-5678", "Honda Activa", true);

            StringBuilder info = new StringBuilder();
            info.append("Vehicle Information:\n\n");

            info.append("Car Details:\n").append(car.getVehicleInfo()).append("\n");
            info.append("Base Fare: ₹").append(car.getBaseFare()).append("\n\n");

            info.append("Bike Details:\n").append(bike.getVehicleInfo()).append("\n");
            info.append("Base Fare: ₹").append(bike.getBaseFare()).append("\n");

            outputArea.setText(info.toString());

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error displaying vehicle info: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Update vehicle details when driver is selected
    private void updateVehicleDetails() {
        try {
            String selectedDriver = (String) driverBox.getSelectedItem();
            if (selectedDriver == null) return;

            Vehicle vehicle;
            StringBuilder details = new StringBuilder();

            // Create vehicle based on driver selection
            switch (selectedDriver) {
                case "Driver A":
                    vehicle = new Car("Driver A", "KA-01-1234", 4, true);
                    details.append("Luxury Sedan\n");
                    break;
                case "Driver B":
                    vehicle = new Bike("Driver B", "KA-02-5678", "Honda Activa", true);
                    details.append("Premium Bike\n");
                    break;
                case "Driver C":
                    vehicle = new Car("Driver C", "KA-03-9012", 4, false);
                    details.append("Economy Car\n");
                    break;
                default:
                    vehicleDetailsArea.setText("No vehicle information available");
                    return;
            }

            details.append(vehicle.getVehicleInfo()).append("\n");
            details.append("Base Fare: ₹").append(vehicle.getBaseFare());

            vehicleDetailsArea.setText(details.toString());

        } catch (Exception e) {
            vehicleDetailsArea.setText("Error loading vehicle details: " + e.getMessage());
        }
    }
}
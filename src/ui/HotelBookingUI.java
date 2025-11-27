package ui;
import dao.BookingDAO;
import model.Booking;
import javax.swing.*;
import java.awt.*;
import java.sql.Date;

public class HotelBookingUI extends JFrame {
    JTextField nameField;
    JComboBox<String> roomBox;
    JTextField checkInField, checkOutField;
    JButton submit;

    public HotelBookingUI() {
        setTitle("Hotel Booking System");
        setSize(400, 300);
        setLayout(new GridLayout(5, 2));

        add(new JLabel("Name:"));
        nameField = new JTextField();
        add(nameField);

        add(new JLabel("Room Type:"));
        roomBox = new JComboBox<>(new String[]{"Single", "Double", "Suite"});
        add(roomBox);

        add(new JLabel("Check-In (YYYY-MM-DD):"));
        checkInField = new JTextField();
        add(checkInField);

        add(new JLabel("Check-Out (YYYY-MM-DD):"));
        checkOutField = new JTextField();
        add(checkOutField);

        submit = new JButton("Book Now");
        submit.addActionListener(e -> {
            try {
                Booking booking = new Booking();
                booking.setName(nameField.getText());
                booking.setRoomType((String) roomBox.getSelectedItem());
                booking.setCheckIn(Date.valueOf(checkInField.getText()));
                booking.setCheckOut(Date.valueOf(checkOutField.getText()));
                new BookingDAO().addBooking(booking);
                JOptionPane.showMessageDialog(this, "Booking Successful!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });
        add(submit);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }
}
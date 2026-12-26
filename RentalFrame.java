package GUI;

import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import Exceptions.RentalException;
import Has_A_Classes.Customer;
import Has_A_Classes.Rental;
import SystemClassAndMain.CarRentalManagementSystem;

/**
 * Window for adding a customer, renting a vehicle and returning a vehicle.
 */
public class RentalFrame extends JFrame {

	private static final long serialVersionUID = 1L;

	private CarRentalManagementSystem system;

	private JTextField txtCustomerId = new JTextField(14);
	private JTextField txtName = new JTextField();
	private JTextField txtEmail = new JTextField();
	private JTextField txtPhone = new JTextField();
	private JButton btnAddCustomer = new JButton("Add Customer");

	private JTextField txtRentCustomerId = new JTextField(14);
	private JTextField txtVehicleId = new JTextField();
	private JTextField txtDays = new JTextField();
	private JButton btnRent = new JButton("Rent");

	private JTextField txtRentalId = new JTextField(14);
	private JButton btnReturn = new JButton("Return");

	/**
	 * Creates the window.
	 *
	 * @param system the system class
	 */
	public RentalFrame(CarRentalManagementSystem system) {
		this.system = system;
		setTitle("Customer / Rental");

		JPanel customerPanel = new JPanel(new GridLayout(0, 2, 8, 8));
		customerPanel.setBorder(BorderFactory.createTitledBorder("New Customer"));
		customerPanel.add(new JLabel("Customer ID:"));
		customerPanel.add(txtCustomerId);
		customerPanel.add(new JLabel("Name:"));
		customerPanel.add(txtName);
		customerPanel.add(new JLabel("Email:"));
		customerPanel.add(txtEmail);
		customerPanel.add(new JLabel("Phone Number:"));
		customerPanel.add(txtPhone);
		customerPanel.add(new JLabel());
		customerPanel.add(btnAddCustomer);

		JPanel rentPanel = new JPanel(new GridLayout(0, 2, 8, 8));
		rentPanel.setBorder(BorderFactory.createTitledBorder("Rent"));
		rentPanel.add(new JLabel("Customer ID:"));
		rentPanel.add(txtRentCustomerId);
		rentPanel.add(new JLabel("Vehicle ID:"));
		rentPanel.add(txtVehicleId);
		rentPanel.add(new JLabel("Rental Days:"));
		rentPanel.add(txtDays);
		rentPanel.add(new JLabel());
		rentPanel.add(btnRent);

		JPanel returnPanel = new JPanel(new GridLayout(0, 2, 8, 8));
		returnPanel.setBorder(BorderFactory.createTitledBorder("Return"));
		returnPanel.add(new JLabel("Rental ID:"));
		returnPanel.add(txtRentalId);
		returnPanel.add(new JLabel());
		returnPanel.add(btnReturn);

		JPanel contentPane = new JPanel();
		contentPane.setLayout(new BoxLayout(contentPane, BoxLayout.Y_AXIS));
		contentPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		contentPane.add(customerPanel);
		contentPane.add(rentPanel);
		contentPane.add(returnPanel);
		setContentPane(contentPane);
		pack();
		setLocationRelativeTo(null);

		btnAddCustomer.addActionListener(e -> addCustomer());
		btnRent.addActionListener(e -> rent());
		btnReturn.addActionListener(e -> returnVehicle());
	}

	private void addCustomer() {
		try {
			int id = Integer.parseInt(txtCustomerId.getText().trim());
			system.addCustomer(new Customer(id, txtName.getText().trim(), txtEmail.getText().trim(),
					txtPhone.getText().trim()));
			JOptionPane.showMessageDialog(this, "Customer is added.");
		} catch (NumberFormatException e) {
			JOptionPane.showMessageDialog(this, "Customer ID must be a whole number.");
		} catch (RentalException e) {
			JOptionPane.showMessageDialog(this, e.getMessage());
		}
	}

	private void rent() {
		try {
			int customerId = Integer.parseInt(txtRentCustomerId.getText().trim());
			int vehicleId = Integer.parseInt(txtVehicleId.getText().trim());
			int days = Integer.parseInt(txtDays.getText().trim());
			Rental rental = system.createRental(system.searchCustomerById(customerId),
					system.searchVehicleById(vehicleId), days);
			JOptionPane.showMessageDialog(this, String.format("Total price: %.2f TL", rental.calculateTotalPrice()));
		} catch (NumberFormatException e) {
			JOptionPane.showMessageDialog(this, "IDs and rental days must be whole numbers.");
		} catch (RentalException e) {
			JOptionPane.showMessageDialog(this, e.getMessage());
		}
	}

	private void returnVehicle() {
		try {
			system.returnVehicle(Integer.parseInt(txtRentalId.getText().trim()));
			JOptionPane.showMessageDialog(this, "Vehicle is returned.");
		} catch (NumberFormatException e) {
			JOptionPane.showMessageDialog(this, "Rental ID must be a whole number.");
		} catch (RentalException e) {
			JOptionPane.showMessageDialog(this, e.getMessage());
		}
	}
}

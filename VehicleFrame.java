package GUI;

import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import Exceptions.RentalException;
import Is_A_Classes.SUV;
import Is_A_Classes.Sedan;
import SystemClassAndMain.CarRentalManagementSystem;

/**
 * Window for adding a sedan or an SUV.
 */
public class VehicleFrame extends JFrame {

	private static final long serialVersionUID = 1L;

	private CarRentalManagementSystem system;

	private JComboBox<String> cmbType = new JComboBox<>(new String[] { "Sedan", "SUV" });
	private JTextField txtId = new JTextField(14);
	private JTextField txtBrand = new JTextField();
	private JTextField txtModel = new JTextField();
	private JTextField txtPrice = new JTextField();
	private JTextField txtTrunk = new JTextField();
	private JComboBox<String> cmbFourWheel = new JComboBox<>(new String[] { "Yes", "No" });
	private JButton btnAdd = new JButton("Add");
	private JButton btnBack = new JButton("Back");

	/**
	 * Creates the window.
	 *
	 * @param system the system class
	 */
	public VehicleFrame(CarRentalManagementSystem system) {
		this.system = system;
		setTitle("Add Vehicle");

		JPanel contentPane = new JPanel(new GridLayout(0, 2, 8, 8));
		contentPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		contentPane.add(new JLabel("Type:"));
		contentPane.add(cmbType);
		contentPane.add(new JLabel("Vehicle ID:"));
		contentPane.add(txtId);
		contentPane.add(new JLabel("Brand:"));
		contentPane.add(txtBrand);
		contentPane.add(new JLabel("Model:"));
		contentPane.add(txtModel);
		contentPane.add(new JLabel("Daily Price (TL):"));
		contentPane.add(txtPrice);
		contentPane.add(new JLabel("Trunk Capacity (L):"));
		contentPane.add(txtTrunk);
		contentPane.add(new JLabel("Four Wheel Drive:"));
		contentPane.add(cmbFourWheel);
		contentPane.add(btnAdd);
		contentPane.add(btnBack);
		setContentPane(contentPane);
		pack();
		setLocationRelativeTo(null);

		cmbType.addActionListener(e -> changeType());
		btnAdd.addActionListener(e -> addVehicle());
		btnBack.addActionListener(e -> setVisible(false));
		changeType();
	}

	/** Trunk capacity is only for Sedan, four wheel drive is only for SUV. */
	private void changeType() {
		boolean isSedan = cmbType.getSelectedItem().equals("Sedan");
		txtTrunk.setEnabled(isSedan);
		cmbFourWheel.setEnabled(!isSedan);
	}

	private void addVehicle() {
		try {
			int id = Integer.parseInt(txtId.getText().trim());
			double price = Double.parseDouble(txtPrice.getText().trim());
			if (cmbType.getSelectedItem().equals("Sedan")) {
				double trunk = Double.parseDouble(txtTrunk.getText().trim());
				system.addVehicle(new Sedan(id, txtBrand.getText(), txtModel.getText(), price, trunk));
			} else {
				boolean fourWheel = cmbFourWheel.getSelectedItem().equals("Yes");
				system.addVehicle(new SUV(id, txtBrand.getText(), txtModel.getText(), price, fourWheel));
			}
			JOptionPane.showMessageDialog(this, "Vehicle is added.");
		} catch (NumberFormatException e) {
			JOptionPane.showMessageDialog(this, "ID, price and trunk capacity must be numbers.");
		} catch (RentalException e) {
			JOptionPane.showMessageDialog(this, e.getMessage());
		}
	}
}

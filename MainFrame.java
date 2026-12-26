package GUI;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import Events.RentalEvent;
import Exceptions.RentalException;
import Has_A_Classes.Customer;
import Has_A_Classes.Rental;
import Interface.RentalListener;
import Is_A_Classes.Vehicle;
import SystemClassAndMain.CarRentalManagementSystem;

/**
 * Main window. It listens to the system class and updates the text area when
 * the data changes.
 */
public class MainFrame extends JFrame implements RentalListener {

	private static final long serialVersionUID = 1L;

	private CarRentalManagementSystem system;
	private VehicleFrame vehicleFrame;
	private RentalFrame rentalFrame;

	private JComboBox<String> cmbList = new JComboBox<>(new String[] { "Vehicles", "Customers", "Rentals" });
	private JComboBox<String> cmbSort = new JComboBox<>(new String[] { "Price", "Brand" });
	private JComboBox<String> cmbSearch = new JComboBox<>(new String[] { "ID", "Brand" });
	private JTextField txtSearch = new JTextField();
	private JTextArea textArea = new JTextArea(14, 62);
	private JLabel lblStatus = new JLabel("Welcome");

	private JButton btnDisplay = new JButton("Display");
	private JButton btnSearch = new JButton("Search");
	private JButton btnDelete = new JButton("Delete by ID");
	private JButton btnAddVehicle = new JButton("Add Vehicle");
	private JButton btnRental = new JButton("Customer / Rental");
	private JButton btnRevenue = new JButton("Total Revenue");
	private JButton btnSave = new JButton("Save");

	/**
	 * Creates the main window.
	 *
	 * @param system the system class
	 */
	public MainFrame(CarRentalManagementSystem system) {
		this.system = system;
		vehicleFrame = new VehicleFrame(system);
		rentalFrame = new RentalFrame(system);

		setTitle("Car Rental Management System");
		createLayout();
		createEvents();
		system.addListener(this);
		display();
	}

	private void createLayout() {
		JPanel displayPanel = new JPanel(new GridLayout(1, 0, 8, 0));
		displayPanel.setBorder(BorderFactory.createTitledBorder("Display"));
		displayPanel.add(new JLabel("List:"));
		displayPanel.add(cmbList);
		displayPanel.add(new JLabel("Sort vehicles by:"));
		displayPanel.add(cmbSort);
		displayPanel.add(btnDisplay);

		JPanel searchPanel = new JPanel(new GridLayout(1, 0, 8, 0));
		searchPanel.setBorder(BorderFactory.createTitledBorder("Search / Delete Vehicle"));
		searchPanel.add(new JLabel("Search by:"));
		searchPanel.add(cmbSearch);
		searchPanel.add(txtSearch);
		searchPanel.add(btnSearch);
		searchPanel.add(btnDelete);

		JPanel topPanel = new JPanel(new GridLayout(2, 1, 0, 5));
		topPanel.add(displayPanel);
		topPanel.add(searchPanel);

		JPanel buttonPanel = new JPanel(new GridLayout(1, 0, 8, 0));
		buttonPanel.add(btnAddVehicle);
		buttonPanel.add(btnRental);
		buttonPanel.add(btnRevenue);
		buttonPanel.add(btnSave);

		JPanel bottomPanel = new JPanel(new GridLayout(2, 1, 0, 5));
		bottomPanel.add(lblStatus);
		bottomPanel.add(buttonPanel);

		textArea.setEditable(false);

		JPanel contentPane = new JPanel(new BorderLayout(8, 8));
		contentPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		contentPane.add(topPanel, BorderLayout.NORTH);
		contentPane.add(new JScrollPane(textArea), BorderLayout.CENTER);
		contentPane.add(bottomPanel, BorderLayout.SOUTH);
		setContentPane(contentPane);
		pack();
		setLocationRelativeTo(null);
	}

	private void createEvents() {
		btnDisplay.addActionListener(e -> display());
		btnSearch.addActionListener(e -> search());
		btnDelete.addActionListener(e -> delete());
		btnAddVehicle.addActionListener(e -> vehicleFrame.setVisible(true));
		btnRental.addActionListener(e -> rentalFrame.setVisible(true));
		btnRevenue.addActionListener(e -> showRevenue());
		btnSave.addActionListener(e -> save());

		// the data is also saved when the main window is closed
		setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
		addWindowListener(new WindowAdapter() {
			@Override
			public void windowClosing(WindowEvent e) {
				save();
				System.exit(0);
			}
		});
	}

	/**
	 * Called by the system class when the data changes. It shows the changed list in
	 * the text area.
	 */
	@Override
	public void dataChanged(RentalEvent<?> event) {
		if (event.getItem() instanceof Vehicle)
			cmbList.setSelectedItem("Vehicles");
		else if (event.getItem() instanceof Customer)
			cmbList.setSelectedItem("Customers");
		else if (event.getItem() instanceof Rental)
			cmbList.setSelectedItem("Rentals");
		display();
		lblStatus.setText(event.getType() + ": " + event.getItem());
	}

	private void display() {
		if (cmbSort.getSelectedItem().equals("Price"))
			system.sortVehiclesByPrice();
		else
			system.sortVehiclesByBrand();

		if (cmbList.getSelectedItem().equals("Vehicles"))
			textArea.setText(system.displayVehicles());
		else if (cmbList.getSelectedItem().equals("Customers"))
			textArea.setText(system.displayCustomers());
		else
			textArea.setText(system.displayRentals());
	}

	private void search() {
		if (txtSearch.getText().isBlank()) {
			showError("Please enter an ID or a brand.");
			return;
		}
		if (cmbSearch.getSelectedItem().equals("Brand")) {
			textArea.setText(system.searchVehicleByBrand(txtSearch.getText()));
			return;
		}
		try {
			Vehicle vehicle = system.searchVehicleById(Integer.parseInt(txtSearch.getText().trim()));
			textArea.setText(vehicle == null ? "No record found." : vehicle.toString());
		} catch (NumberFormatException e) {
			showError("Vehicle ID must be a whole number.");
		}
	}

	private void delete() {
		try {
			boolean deleted = system.deleteVehicle(Integer.parseInt(txtSearch.getText().trim()));
			if (deleted)
				txtSearch.setText("");
			else
				showError("There is no vehicle with this ID.");
		} catch (NumberFormatException e) {
			showError("To delete a vehicle, enter its ID as a whole number.");
		} catch (RentalException e) {
			showError(e.getMessage());
		}
	}

	private void showRevenue() {
		lblStatus.setText(String.format("Total revenue: %.2f TL", system.calculateTotalRevenue()));
	}

	private void save() {
		try {
			system.saveData(CarRentalManagementSystem.DATA_FILE);
			lblStatus.setText("Data is saved.");
		} catch (RentalException e) {
			showError(e.getMessage());
		}
	}

	private void showError(String message) {
		JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
	}
}

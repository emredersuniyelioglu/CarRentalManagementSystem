package SystemClassAndMain;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

import Events.RentalEvent;
import Exceptions.RentalException;
import Has_A_Classes.Customer;
import Has_A_Classes.Rental;
import Interface.RentalListener;
import Is_A_Classes.Vehicle;

/**
 * System class. It keeps all the data and does all the operations. The GUI
 * reaches the data only by calling the methods of this class.
 */
public class CarRentalManagementSystem {

	/** Maximum number of vehicles. */
	public static final int MAX_CAPACITY = 100;
	/** Name of the data file. */
	public static final String DATA_FILE = "rental.dat";

	private ArrayList<Vehicle> vehicles = new ArrayList<>();
	private ArrayList<Customer> customers = new ArrayList<>();
	private ArrayList<Rental> rentals = new ArrayList<>();
	private Set<Integer> rentedVehicleIds = new HashSet<>();
	private ArrayList<RentalListener> listeners = new ArrayList<>();

	// ---------- custom event ----------

	/**
	 * Registers a listener.
	 *
	 * @param listener the listener that will be informed about the changes
	 */
	public void addListener(RentalListener listener) {
		listeners.add(listener);
	}

	/**
	 * Generic method that creates the event and informs all listeners.
	 *
	 * @param <T>  type of the changed object
	 * @param type ADDED, REMOVED or UPDATED
	 * @param item the changed object
	 */
	private <T> void fireEvent(String type, T item) {
		RentalEvent<T> event = new RentalEvent<>(type, item);
		for (RentalListener listener : listeners)
			listener.dataChanged(event);
	}

	// ---------- add ----------

	/**
	 * Adds a vehicle.
	 *
	 * @param vehicle the new vehicle
	 * @throws RentalException if the system is full or the id is already used
	 */
	public void addVehicle(Vehicle vehicle) throws RentalException {
		if (vehicles.size() >= MAX_CAPACITY)
			throw new RentalException("Vehicle capacity is full.");
		if (vehicles.contains(vehicle))
			throw new RentalException("This vehicle ID is already used.");
		vehicles.add(vehicle);
		fireEvent("ADDED", vehicle);
	}

	/**
	 * Adds a customer.
	 *
	 * @param customer the new customer
	 * @throws RentalException if the id is already used
	 */
	public void addCustomer(Customer customer) throws RentalException {
		if (searchCustomerById(customer.getCustomerId()) != null)
			throw new RentalException("This customer ID is already used.");
		customers.add(customer);
		fireEvent("ADDED", customer);
	}

	/**
	 * Rents a vehicle to a customer.
	 *
	 * @param customer the customer
	 * @param vehicle  the vehicle
	 * @param days     the number of rental days
	 * @return the created rental
	 * @throws RentalException if the customer or vehicle is not found, the vehicle is
	 *                         already rented or the number of days is invalid
	 */
	public Rental createRental(Customer customer, Vehicle vehicle, int days) throws RentalException {
		if (customer == null || vehicle == null)
			throw new RentalException("Customer or vehicle is not found.");
		if (rentedVehicleIds.contains(vehicle.getVehicleId()))
			throw new RentalException("This vehicle is already rented.");

		Rental rental = new Rental(rentals.size() + 1, customer, vehicle, days);
		rentals.add(rental);
		rentedVehicleIds.add(vehicle.getVehicleId());
		vehicle.setAvailable(false);
		fireEvent("ADDED", rental);
		return rental;
	}

	/**
	 * Returns a rented vehicle.
	 *
	 * @param rentalId the id of the rental
	 * @throws RentalException if there is no active rental with this id
	 */
	public void returnVehicle(int rentalId) throws RentalException {
		for (Rental rental : rentals) {
			if (rental.getRentalId() == rentalId && !rental.isReturned()) {
				rental.returnVehicle();
				rentedVehicleIds.remove(rental.getVehicle().getVehicleId());
				fireEvent("UPDATED", rental);
				return;
			}
		}
		throw new RentalException("There is no active rental with id " + rentalId + ".");
	}

	// ---------- search and delete ----------

	/**
	 * Searches a vehicle by id.
	 *
	 * @param vehicleId the id
	 * @return the vehicle, or null if it is not found
	 */
	public Vehicle searchVehicleById(int vehicleId) {
		for (Vehicle vehicle : vehicles)
			if (vehicle.getVehicleId() == vehicleId)
				return vehicle;
		return null;
	}

	/**
	 * Searches a customer by id.
	 *
	 * @param customerId the id
	 * @return the customer, or null if it is not found
	 */
	public Customer searchCustomerById(int customerId) {
		for (Customer customer : customers)
			if (customer.getCustomerId() == customerId)
				return customer;
		return null;
	}

	/**
	 * Searches the vehicles by brand.
	 *
	 * @param brand the brand, upper or lower case is not important
	 * @return the information of the found vehicles
	 */
	public String searchVehicleByBrand(String brand) {
		ArrayList<Vehicle> result = new ArrayList<>();
		for (Vehicle vehicle : vehicles)
			if (vehicle.getBrand().equalsIgnoreCase(brand.trim()))
				result.add(vehicle);
		return listToString(result);
	}

	/**
	 * Deletes a vehicle.
	 *
	 * @param vehicleId the id
	 * @return true if it is deleted, false if it is not found
	 * @throws RentalException if the vehicle is rented now
	 */
	public boolean deleteVehicle(int vehicleId) throws RentalException {
		Vehicle vehicle = searchVehicleById(vehicleId);
		if (vehicle == null)
			return false;
		if (rentedVehicleIds.contains(vehicleId))
			throw new RentalException("A rented vehicle cannot be deleted.");
		vehicles.remove(vehicle);
		fireEvent("REMOVED", vehicle);
		return true;
	}

	// ---------- sort ----------

	/**
	 * Sorts the vehicles by daily price. It uses Vehicle.compareTo().
	 */
	public void sortVehiclesByPrice() {
		Collections.sort(vehicles);
	}

	/**
	 * Sorts the vehicles by brand. The Comparator is given as a lambda expression.
	 */
	public void sortVehiclesByBrand() {
		vehicles.sort((v1, v2) -> v1.getBrand().compareToIgnoreCase(v2.getBrand()));
	}

	// ---------- calculation ----------

	/**
	 * Calculates the total price of all rentals.
	 *
	 * @return the total revenue
	 */
	public double calculateTotalRevenue() {
		double total = 0;
		for (Rental rental : rentals)
			total += rental.calculateTotalPrice();
		return total;
	}

	// ---------- display ----------

	/**
	 * Returns the information of all vehicles.
	 *
	 * @return one vehicle in each line
	 */
	public String displayVehicles() {
		return listToString(vehicles);
	}

	/**
	 * Returns the information of all customers.
	 *
	 * @return one customer in each line
	 */
	public String displayCustomers() {
		return listToString(customers);
	}

	/**
	 * Returns the information of all rentals.
	 *
	 * @return one rental in each line
	 */
	public String displayRentals() {
		return listToString(rentals);
	}

	/**
	 * Generic method that converts any list to a String.
	 *
	 * @param <T>  type of the elements
	 * @param list the list
	 * @return one element in each line
	 */
	private static <T> String listToString(ArrayList<T> list) {
		if (list.isEmpty())
			return "No record found.";
		String text = "";
		for (T item : list)
			text += item + "\n";
		return text;
	}

	// ---------- file ----------

	/**
	 * Saves all data to a serialized file.
	 *
	 * @param fileName the name of the file
	 * @throws RentalException if the file cannot be written
	 */
	public void saveData(String fileName) throws RentalException {
		try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(fileName))) {
			out.writeObject(vehicles);
			out.writeObject(customers);
			out.writeObject(rentals);
			out.writeObject(rentedVehicleIds);
		} catch (IOException e) {
			throw new RentalException("Data could not be saved: " + e.getMessage());
		}
	}

	/**
	 * Loads all data from a serialized file. If the file does not exist, the system
	 * stays empty.
	 *
	 * @param fileName the name of the file
	 * @throws RentalException if the file cannot be read
	 */
	@SuppressWarnings("unchecked")
	public void loadData(String fileName) throws RentalException {
		if (!new File(fileName).exists())
			return;
		try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(fileName))) {
			vehicles = (ArrayList<Vehicle>) in.readObject();
			customers = (ArrayList<Customer>) in.readObject();
			rentals = (ArrayList<Rental>) in.readObject();
			rentedVehicleIds = (Set<Integer>) in.readObject();
		} catch (IOException | ClassNotFoundException e) {
			throw new RentalException("Data could not be loaded: " + e.getMessage());
		}
	}
}

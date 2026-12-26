package Has_A_Classes;

import java.io.Serializable;

import Exceptions.RentalException;
import Interface.Discountable;
import Is_A_Classes.Vehicle;

/**
 * A rental has a customer and a vehicle ("has-a" relationship).
 */
public class Rental implements Serializable {

	private static final long serialVersionUID = 1L;

	private int rentalId;
	private Customer customer;
	private Vehicle vehicle;
	private int rentalDays;
	private boolean isReturned;

	/**
	 * Creates a rental.
	 *
	 * @param rentalId   the id
	 * @param customer   the customer
	 * @param vehicle    the rented vehicle
	 * @param rentalDays the number of days
	 * @throws RentalException if the number of days is invalid
	 */
	public Rental(int rentalId, Customer customer, Vehicle vehicle, int rentalDays) throws RentalException {
		if (rentalDays <= 0)
			throw new RentalException("Rental days must be greater than 0.");

		this.rentalId = rentalId;
		this.customer = customer;
		this.vehicle = vehicle;
		this.rentalDays = rentalDays;
		this.isReturned = false;
	}

	/**
	 * Calculates the price after the discount. The discount rule is selected by
	 * polymorphism, because the vehicle can be a Sedan or an SUV.
	 *
	 * @return the total price
	 */
	public double calculateTotalPrice() {
		double price = vehicle.calculateRentalPrice(rentalDays);
		Discountable discountable = vehicle;
		return discountable.applyDiscount(price, rentalDays);
	}

	/**
	 * Finishes the rental and makes the vehicle available again.
	 */
	public void returnVehicle() {
		isReturned = true;
		vehicle.setAvailable(true);
	}

	/**
	 * Returns the rental id.
	 *
	 * @return the rental id
	 */
	public int getRentalId() {
		return rentalId;
	}

	/**
	 * Returns the vehicle.
	 *
	 * @return the vehicle
	 */
	public Vehicle getVehicle() {
		return vehicle;
	}

	/**
	 * Tells whether the vehicle is returned.
	 *
	 * @return true if the vehicle is returned
	 */
	public boolean isReturned() {
		return isReturned;
	}

	@Override
	public String toString() {
		return rentalId + " - " + customer.getName() + ", Vehicle " + vehicle.getVehicleId() + " ("
				+ vehicle.getBrand() + "), " + rentalDays + " days, "
				+ String.format("%.2f", calculateTotalPrice()) + " TL, " + (isReturned ? "Returned" : "Active");
	}
}

package Is_A_Classes;

import java.io.Serializable;

import Annotations.VehicleInfo;
import Exceptions.RentalException;
import Interface.Discountable;

/**
 * Abstract superclass of all vehicles in the rental system.
 */
public abstract class Vehicle implements Discountable, Comparable<Vehicle>, Serializable {

	private static final long serialVersionUID = 1L;

	/** Highest daily price that can be entered. */
	public static final double MAX_PRICE = 100000;

	private int vehicleId;
	private String brand;
	private String model;
	/** Price of one day, used by the subclasses in their calculations. */
	protected double dailyPrice;
	private boolean isAvailable;

	/**
	 * Creates an available vehicle.
	 *
	 * @param vehicleId  the id
	 * @param brand      the brand
	 * @param model      the model
	 * @param dailyPrice the price of one day
	 * @throws RentalException if one of the values is invalid
	 */
	public Vehicle(int vehicleId, String brand, String model, double dailyPrice) throws RentalException {
		if (vehicleId <= 0)
			throw new RentalException("ID must be greater than 0.");
		if (brand.isBlank() || model.isBlank())
			throw new RentalException("Brand and model cannot be empty.");
		if (!isValidPrice(dailyPrice))
			throw new RentalException("Daily price must be between 0 and " + MAX_PRICE + ".");

		this.vehicleId = vehicleId;
		this.brand = brand.trim();
		this.model = model.trim();
		this.dailyPrice = dailyPrice;
		this.isAvailable = true;
	}

	/**
	 * Checks a daily price.
	 *
	 * @param price the price
	 * @return true if it is greater than 0 and not greater than MAX_PRICE
	 */
	public static boolean isValidPrice(double price) {
		return price > 0 && price <= MAX_PRICE;
	}

	/**
	 * Calculates the rental price without any discount.
	 *
	 * @param days the number of rental days
	 * @return the price before the discount
	 */
	public abstract double calculateRentalPrice(int days);

	/**
	 * Returns the vehicle id.
	 *
	 * @return the vehicle id
	 */
	public int getVehicleId() {
		return vehicleId;
	}

	/**
	 * Returns the brand.
	 *
	 * @return the brand
	 */
	public String getBrand() {
		return brand;
	}

	/**
	 * Tells whether the vehicle can be rented now.
	 *
	 * @return true if the vehicle is available
	 */
	public boolean isAvailable() {
		return isAvailable;
	}

	/**
	 * Changes the availability.
	 *
	 * @param isAvailable the new availability
	 */
	public void setAvailable(boolean isAvailable) {
		this.isAvailable = isAvailable;
	}

	/**
	 * Compares the vehicles by daily price, from cheap to expensive.
	 */
	@Override
	public int compareTo(Vehicle other) {
		return Double.compare(dailyPrice, other.dailyPrice);
	}

	/**
	 * Two vehicles are equal if their ids are the same.
	 */
	@Override
	public boolean equals(Object obj) {
		if (!(obj instanceof Vehicle))
			return false;
		Vehicle other = (Vehicle) obj;
		return vehicleId == other.vehicleId;
	}

	@Override
	public int hashCode() {
		return Integer.hashCode(vehicleId);
	}

	/**
	 * Returns the vehicle information. The type name is read from the VehicleInfo
	 * annotation of the subclass.
	 */
	@Override
	public String toString() {
		VehicleInfo info = getClass().getAnnotation(VehicleInfo.class);
		return vehicleId + " - " + info.type() + " " + brand + " " + model + ", " + dailyPrice + " TL/day, "
				+ (isAvailable ? "Available" : "Rented");
	}
}

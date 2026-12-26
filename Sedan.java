package Is_A_Classes;

import Annotations.VehicleInfo;
import Exceptions.RentalException;

/**
 * Sedan type of vehicle.
 */
@VehicleInfo(type = "Sedan")
public class Sedan extends Vehicle {

	private static final long serialVersionUID = 1L;
	private static final double DISCOUNT_RATE = 0.10;

	private double trunkCapacity;

	/**
	 * Creates a sedan.
	 *
	 * @param vehicleId     the id
	 * @param brand         the brand
	 * @param model         the model
	 * @param dailyPrice    the price of one day
	 * @param trunkCapacity the trunk capacity in liters
	 * @throws RentalException if one of the values is invalid
	 */
	public Sedan(int vehicleId, String brand, String model, double dailyPrice, double trunkCapacity)
			throws RentalException {
		super(vehicleId, brand, model, dailyPrice);
		if (trunkCapacity <= 0)
			throw new RentalException("Trunk capacity must be greater than 0.");
		this.trunkCapacity = trunkCapacity;
	}

	/**
	 * Daily price * days.
	 */
	@Override
	public double calculateRentalPrice(int days) {
		return dailyPrice * days;
	}

	/**
	 * 10% discount for 7 days or more.
	 */
	@Override
	public double applyDiscount(double price, int days) {
		if (days >= 7)
			return price * (1 - DISCOUNT_RATE);
		return price;
	}

	@Override
	public String toString() {
		return super.toString() + ", Trunk: " + trunkCapacity + " L";
	}
}

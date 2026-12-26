package Is_A_Classes;

import Annotations.VehicleInfo;
import Exceptions.RentalException;

/**
 * SUV type of vehicle.
 */
@VehicleInfo(type = "SUV")
public class SUV extends Vehicle {

	private static final long serialVersionUID = 1L;
	private static final double FOUR_WHEEL_FEE = 200;
	private static final double DISCOUNT_RATE = 0.15;

	private boolean fourWheelDrive;

	/**
	 * Creates an SUV.
	 *
	 * @param vehicleId      the id
	 * @param brand          the brand
	 * @param model          the model
	 * @param dailyPrice     the price of one day
	 * @param fourWheelDrive true if it has four wheel drive
	 * @throws RentalException if one of the values is invalid
	 */
	public SUV(int vehicleId, String brand, String model, double dailyPrice, boolean fourWheelDrive)
			throws RentalException {
		super(vehicleId, brand, model, dailyPrice);
		this.fourWheelDrive = fourWheelDrive;
	}

	/**
	 * Daily price * days. Four wheel drive costs 200 TL more for each day.
	 */
	@Override
	public double calculateRentalPrice(int days) {
		double price = dailyPrice * days;
		if (fourWheelDrive)
			price += FOUR_WHEEL_FEE * days;
		return price;
	}

	/**
	 * 15% discount for 5 days or more.
	 */
	@Override
	public double applyDiscount(double price, int days) {
		if (days >= 5)
			return price * (1 - DISCOUNT_RATE);
		return price;
	}

	@Override
	public String toString() {
		return super.toString() + ", 4WD: " + (fourWheelDrive ? "Yes" : "No");
	}
}

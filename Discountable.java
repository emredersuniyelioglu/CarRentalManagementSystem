package Interface;

/**
 * Implemented by everything that can give a discount on its rental price.
 * It is used for polymorphism: every vehicle type has its own discount rule.
 */
public interface Discountable {

	/**
	 * Applies the discount rule of the class.
	 *
	 * @param price the price before the discount
	 * @param days  the number of rental days
	 * @return the price after the discount
	 */
	double applyDiscount(double price, int days);
}

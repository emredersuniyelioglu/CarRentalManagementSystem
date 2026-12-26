package Has_A_Classes;

import java.io.Serializable;

import Exceptions.RentalException;

/**
 * Customer who rents vehicles.
 */
public class Customer implements Serializable {

	private static final long serialVersionUID = 1L;

	private int customerId;
	private String name;
	private String email;
	private String phoneNumber;

	/**
	 * Creates a customer.
	 *
	 * @param customerId  the id
	 * @param name        the full name
	 * @param email       the email address
	 * @param phoneNumber the phone number, only digits
	 * @throws RentalException if one of the values is invalid
	 */
	public Customer(int customerId, String name, String email, String phoneNumber) throws RentalException {
		if (customerId <= 0)
			throw new RentalException("ID must be greater than 0.");
		if (name.isBlank())
			throw new RentalException("Name cannot be empty.");
		if (!email.matches(".+@.+\\..+"))
			throw new RentalException("Email must be like name@site.com");
		if (!phoneNumber.matches("[0-9]{10,11}"))
			throw new RentalException("Phone number must be 10 or 11 digits.");

		this.customerId = customerId;
		this.name = name;
		this.email = email;
		this.phoneNumber = phoneNumber;
	}

	/**
	 * Returns the customer id.
	 *
	 * @return the customer id
	 */
	public int getCustomerId() {
		return customerId;
	}

	/**
	 * Returns the name.
	 *
	 * @return the name
	 */
	public String getName() {
		return name;
	}

	@Override
	public String toString() {
		return customerId + " - " + name + ", " + email + ", " + phoneNumber;
	}
}

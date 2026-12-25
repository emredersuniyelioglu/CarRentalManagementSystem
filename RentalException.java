package Exceptions;

/**
 * Custom checked exception. It is thrown when the given data is invalid or the
 * requested operation is not allowed.
 */
public class RentalException extends Exception {

	private static final long serialVersionUID = 1L;

	/**
	 * Creates the exception.
	 *
	 * @param message the reason, it is shown to the user in the GUI
	 */
	public RentalException(String message) {
		super(message);
	}
}

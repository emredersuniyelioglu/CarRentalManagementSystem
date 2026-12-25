package Events;

/**
 * Custom generic event. The changed object can be a Vehicle, a Customer or a
 * Rental, so its type is given with the type parameter.
 *
 * @param <T> type of the changed object
 */
public class RentalEvent<T> {

	private final String type;
	private final T item;

	/**
	 * Creates an event.
	 *
	 * @param type ADDED, REMOVED or UPDATED
	 * @param item the changed object
	 */
	public RentalEvent(String type, T item) {
		this.type = type;
		this.item = item;
	}

	/**
	 * Returns the event type.
	 *
	 * @return ADDED, REMOVED or UPDATED
	 */
	public String getType() {
		return type;
	}

	/**
	 * Returns the changed object.
	 *
	 * @return the changed object
	 */
	public T getItem() {
		return item;
	}
}

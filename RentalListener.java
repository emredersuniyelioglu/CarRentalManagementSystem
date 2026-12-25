package Interface;

import Events.RentalEvent;

/**
 * Custom listener. Classes that want to be informed about the changes in the
 * system implement this interface and register themselves to the system class.
 */
public interface RentalListener {

	/**
	 * Called by the system class when data is added, removed or updated.
	 *
	 * @param event the event that keeps what happened and which object changed
	 */
	void dataChanged(RentalEvent<?> event);
}

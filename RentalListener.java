package Interface;

import Events.RentalEvent;

public interface RentalListener {

	/**
	 * Called by the system class when data is added, removed or updated.
	 */
	void dataChanged(RentalEvent<?> event);
}

package Events;


public class RentalEvent<T> {

	private final String type;
	private final T item;

	
	public RentalEvent(String type, T item) {
		this.type = type;
		this.item = item;
	}

	 
	public String getType() {
		return type;
	}

	
	public T getItem() {
		return item;
	}
}

package Annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Custom annotation that keeps the type name of a vehicle class. It is written
 * above Sedan and SUV, and Vehicle.toString() reads it at runtime.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface VehicleInfo {

	/**
	 * Name of the vehicle type.
	 *
	 * @return the type name
	 */
	String type();
}

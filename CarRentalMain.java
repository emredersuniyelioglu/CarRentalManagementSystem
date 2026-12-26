package SystemClassAndMain;

import javax.swing.JOptionPane;

import Exceptions.RentalException;
import GUI.MainFrame;

/**
 * Starts the program.
 */
public class CarRentalMain {

	/**
	 * Loads the saved data and opens the main frame.
	 *
	 * @param args not used
	 */
	public static void main(String[] args) {
		CarRentalManagementSystem system = new CarRentalManagementSystem();
		try {
			system.loadData(CarRentalManagementSystem.DATA_FILE);
		} catch (RentalException e) {
			JOptionPane.showMessageDialog(null, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
		}
		MainFrame frame = new MainFrame(system);
		frame.setVisible(true);
	}
}

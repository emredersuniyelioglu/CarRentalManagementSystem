package SystemClassAndMain;

import javax.swing.JOptionPane;

import Exceptions.RentalException;
import GUI.MainFrame;


public class CarRentalMain {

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

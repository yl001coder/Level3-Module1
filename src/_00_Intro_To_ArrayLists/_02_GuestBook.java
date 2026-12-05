package _00_Intro_To_ArrayLists;

import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JFrame;
import javax.swing.JPanel;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import java.util.ArrayList;

public class _02_GuestBook implements ActionListener{
    /*
     * Create a GUI with two buttons. One button reads "Add Name" and the other
     * button reads "View Names". When the add name button is clicked, display
     * an input dialog that asks the user to enter a name. Add that name to an
     * ArrayList. When the "View Names" button is clicked, display a message
     * dialog that displays all the names added to the list. Format the list as
     * follows:
     * Guest #1: Bob Banders
     * Guest #2: Sandy Summers
     * Guest #3: Greg Ganders
     * Guest #4: Donny Doners
     */
	
	ArrayList<String> names = new ArrayList<String>();
	JButton addName = new JButton();
	JPanel panel = new JPanel();
	JFrame frame = new JFrame();
	JButton viewNames = new JButton();
	
	public void run() {
		
	}
	
	
	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		JButton button = (JButton) e.getSource();
		
		if(button == addName) {
			String name = JOptionPane.showInputDialog(panel,"What name would you like to add?");
			names.add(name);
			
		}
		if(button == viewNames) {
			
		}
	}
	
	public static void main(String[] chips) {
		
	}
	
}

package searchAlgorithms;
import javax.swing.*;
import java.awt.*;

public class Driver {
	public static void main(String[] args) {
		//create a frame. 
		JFrame frame;
		frame= new JFrame("Search Efficiency Comparisions Demo");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		frame.getContentPane().add(new DriverPanel(50)); // change array size here.  
		
		frame.pack();
		frame.setVisible(true);
         
	}

}

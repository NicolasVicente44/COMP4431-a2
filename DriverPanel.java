package searchAlgorithms;
import javax.swing.*;
import java.awt.*;

public class DriverPanel extends JPanel {
	private Searcher s1, s2, s3;
	private static int N;
 //draw the panel
	public DriverPanel(int Num) {
		N =Num;
		// s1 is a Searcher that uses linear search to fill the array counter
		s1 = new Searcher(N); 
		//update here the s1 instance of the array: counter  
		
		// s2 is a Searcher that uses binary search to fill the array counter
		s2 = new Searcher(N);		
		//update here the s2 instance of the array: counter  
		
		// s3 is a Searcher that uses random search to fill the array counter
		s3 = new Searcher(N);
		//update here the s3 instance of the array: counter  

		setPreferredSize(new Dimension(1200, 900));
		setBackground(Color.lightGray);
	}
	

	public void paintComponent(Graphics pg) {
		int baseYvalue=130;
		int baseXvalue=30;
		super.paintComponent(pg);
		
		Font myFont = new Font ("Courier New", 1, 20);
		pg.setFont (myFont);
		pg.drawString ("Nicolas Vicente", 500, 30); // change it to your name. 
		pg.drawString ("1271740", 500, 50); // change it to your ID.
		
		// the remainder of this method is the lay-out, no need to change them. 
		pg.setColor(Color.RED);
		pg.drawString ("LINEAR SEARCH", baseXvalue, baseYvalue-30);
		pg.drawString("Min. Steps: " + Integer.toString(s1.getMin()), baseXvalue +200, baseYvalue-30);
		pg.drawString("Max. Steps: " + Integer.toString(s1.getMax()), baseXvalue +400, baseYvalue-30);
		pg.drawString("Ave. Steps: " + Integer.toString(s1.getAve()), baseXvalue +600, baseYvalue-30);
		s1.draw(baseXvalue, baseYvalue, pg); 
		
		pg.setColor(Color.BLUE);
		pg.drawString ("BINARY SEARCH", baseXvalue, baseYvalue+170);
		pg.drawString("Min. Steps: " + Integer.toString(s2.getMin()), baseXvalue +200, baseYvalue+170);
		pg.drawString("Max. Steps: " + Integer.toString(s2.getMax()), baseXvalue +400, baseYvalue+170);
		pg.drawString("Ave. Steps: " + Integer.toString(s2.getAve()), baseXvalue +600, baseYvalue+170);		
		s2.draw(baseXvalue, baseYvalue+200, pg);
		
		pg.setColor(Color.BLACK);
		pg.drawString ("RANDOM SEARCH", baseXvalue, baseYvalue+300);
		pg.drawString("Min. Steps: " + Integer.toString(s3.getMin()), baseXvalue +200, baseYvalue+300);
		pg.drawString("Max. Steps: " + Integer.toString(s3.getMax()), baseXvalue +400, baseYvalue+300);
		pg.drawString("Ave. Steps: " + Integer.toString(s3.getAve()), baseXvalue +600, baseYvalue+300);
		s3.draw(baseXvalue, baseYvalue+330, pg);

	}
}

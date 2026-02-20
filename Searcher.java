package searchAlgorithms;
import java.awt.*;
import java.util.Random;

public class Searcher {
	static int N;
	int[] arr;
	int[] counter;
	int min, max, ave;//vars for storing best/worst/average case steps. 
	
	// the constructor. 
	public Searcher(int Num) {
		N=Num;
		min=0; max=0; ave=0; 
        arr = new int[N];        
        counter = new int[N];
        
        // create the array: arr.
        for(int i=0; i<N; i++) {
        	arr[i]=i; 
        	
        	// values of the counter are all set to 80, so the program has bars to display
        	counter[i]=80; 
        }
	}
	

	// here: use linear search to fill the array "counter."	
	
	// here: use binary search to fill the array "counter."

	// here: use random search to fill the array "counter."	
	
	
    // getters for the vars. 
	int getMin() {return this.min;}
	int getMax() {return this.max;}
	int getAve() {return this.ave;}
	
	public void draw(int baseX, int baseY, Graphics pg) {
		int interval=10;
		// display the value range from 0 to N-1 at both ends. 
		pg.drawString(Integer.toString(0), baseX, baseY-10);
		pg.drawString(Integer.toString(N-1), baseX+(N-1)*interval, baseY-10);
        
		// values in the array "counter" are displayed as an array of vertical bars.
		for(int i=0; i<N; i++) {
		   pg.fillRect(baseX+i*interval, baseY, 7, counter[i]);		
		}
	}

}

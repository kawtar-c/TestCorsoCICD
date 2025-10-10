package main;
import java.awt.Dimension;
import javax.swing.JFrame;
import javax.swing.WindowConstants;

public class HelloWorld {
	public static void main(String[] args) {
		System.out.println("ciao mondo!");
		
		showMainWin();

	}
	
	private static void showMainWin() {
		JFrame window = new JFrame() ; 
		window.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
		window.setPreferredSize(new Dimension(400, 200));
		window.pack();
		window.setVisible(true);
			
	}

}

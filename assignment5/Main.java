package assignment5;

public class Main {
	 public static void main(String[] args) {
	        javax.swing.SwingUtilities.invokeLater(() -> {
	            Tempmodel model = new Tempmodel();
	            TempView view = new TempView();
	            new TempController(model, view);
	        });
	    }
}

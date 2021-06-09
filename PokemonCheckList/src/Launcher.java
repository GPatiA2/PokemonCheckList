import javax.swing.SwingUtilities;

public class Launcher {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ListaPokemon l = new ListaPokemon();
		Controller c = new Controller(l);
		
		System.out.println("A");
		
		SwingUtilities.invokeLater(new Runnable() {

			@Override
			public void run() {
				// TODO Auto-generated method stub
				new MainWindow(c);
				
			}
			
		});
		
		
	}
}

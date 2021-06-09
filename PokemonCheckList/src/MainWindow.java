import java.awt.BorderLayout;
import java.awt.Color;

import javax.swing.BorderFactory;
import javax.swing.JComponent;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.border.Border;

public class MainWindow extends JFrame {
	
	Controller c;
	ListaPokemones lp;
	JList<String> llp;
	
	public MainWindow(Controller c) {
		super();
		this.c = c;
		initGUI();
	}
	
	private void initGUI() {
		JPanel mp = new JPanel();
		this.setContentPane(mp);
		
		mp.setLayout(new BorderLayout());
		mp.add(new ControlPanel(c,this), BorderLayout.PAGE_START);
		
		System.out.println("AB");
		
		
		lp = new ListaPokemones(c);
		llp = new JList<String>(lp);
		
		JPanel listaPanel = createInfoPanel(llp);
		
		mp.add(listaPanel , BorderLayout.CENTER);
		
		
		System.out.println("ABC");
		
		this.pack();
		this.setVisible(true);
	}
	
	private JPanel createInfoPanel(JComponent c) {
		JPanel p = new JPanel(new BorderLayout());
		Border b = BorderFactory.createLineBorder(Color.black, 2);
		p.setBorder(b);
		p.add(new JScrollPane(c));
		return p;
	}
	
	public void marcar() {
		int ind = llp.getSelectedIndex();
		String s = lp.getElementAt(ind);
		c.marcar(s);
	}
	
	public void desmarcar() {
		int ind = llp.getSelectedIndex();
		String s = lp.getElementAt(ind);
		c.desmarcar(s);
	}
	
	public void guardar() {
		JFileChooser fileChooser = new JFileChooser();
		fileChooser.setVisible(true);
		int select = fileChooser.showSaveDialog(this);
		if(select == JFileChooser.APPROVE_OPTION) {
			String f = fileChooser.getSelectedFile().getPath();
			c.guardar(f);
		}
		fileChooser.setVisible(false);
	}
	
	public void cargar() {
		JFileChooser fileChooser = new JFileChooser();
		fileChooser.setVisible(true);
		int select = fileChooser.showDialog(this,"Elige un fichero para cargar");
		if(select == JFileChooser.APPROVE_OPTION) {
			String f = fileChooser.getSelectedFile().getPath();
			c.cargar(f);
		}
		fileChooser.setVisible(false);
	}
	
	public void reset() { c.reset(); } 
}

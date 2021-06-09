import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JPanel;

public class ControlPanel extends JPanel {

	MainWindow mw;
	
	public ControlPanel(Controller c, MainWindow mw) {
		// TODO Auto-generated constructor stub
		super();
		this.mw = mw;
		initGUI();
	}

	private void initGUI() {
		// TODO Auto-generated method stub
		JButton cargar = createButton("cargar");
		JButton guardar = createButton("guardar");
		JButton reset = createButton("reset");
		JButton marcar = createButton("marcar");
		JButton desmarcar = createButton("desmarcar");
		
		cargar.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				mw.cargar();
			}
			
		});
		
		guardar.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				mw.guardar();
			}
			
		});
		
		reset.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				mw.reset();
			}
			
		});
		
		marcar.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				mw.marcar();
			}
			
		});
		
		desmarcar.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				mw.desmarcar();
			}
			
		});
		
		this.setLayout(new BoxLayout(this, BoxLayout.LINE_AXIS));
		
		this.add(cargar);
		this.add(guardar);
		this.add(reset);
		this.add(marcar);
		this.add(desmarcar);
		
		this.setVisible(true);
	}

	private JButton createButton(String string) {
		// TODO Auto-generated method stub
		JButton jb = new JButton(string);
		return jb;
	}

}

import java.util.ArrayList;
import java.util.List;

import javax.swing.AbstractListModel;

public class ListaPokemones extends AbstractListModel<String> implements Observer {
	
	List<Pair<String,Boolean>> l ;
	
	public ListaPokemones(Controller c) {
		l = new ArrayList<Pair<String,Boolean>>();
		c.addObserver(this);
	}
	
	@Override
	public String getElementAt(int arg0) {
		// TODO Auto-generated method stub
		Pair<String,Boolean> p = l.get(arg0);
		if(p.getSecond() == false) {
			return p.getFirst();
		}
		else {
			return "****" + p.getFirst() + "****";
		}
	}

	@Override
	public int getSize() {
		// TODO Auto-generated method stub
		return l.size();
	}

	@Override
	public void actualizaGUI(List<Pair<String, Boolean>> lista) {
		// TODO Auto-generated method stub
		l = lista;
		this.fireContentsChanged(this, 0, lista.size());
		
	}

}

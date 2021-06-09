
public class Controller {
	
	ListaPokemon lp;
	
	public Controller(ListaPokemon l) {
		// TODO Auto-generated constructor stub
		lp = l;
	}

	public void addObserver(Observer o) {
		// TODO Auto-generated method stub
		lp.addObserver(o);
	}

	public void marcar(String s) {
		// TODO Auto-generated method stub
		lp.marcar(s);
	}

	public void desmarcar(String s) {
		// TODO Auto-generated method stub
		lp.desmarcar(s);
	}

	public void guardar(String f) {
		// TODO Auto-generated method stub
		lp.save(f);
	}
	
	public void reset() {
		lp.reset();
	}
	
	public void cargar(String f) {
		lp.cargar(f);
	}

}

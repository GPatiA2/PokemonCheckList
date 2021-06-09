import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.TreeMap;

public class ListaPokemon implements Observable {
	
	private static final String ficheroCarga = "Pokemon.txt";
	
	List<Observer> observadores;
	Map<String,Boolean> pokemones;
	
	public ListaPokemon() {
		observadores = new ArrayList<Observer>();
		pokemones = new TreeMap<String,Boolean>();
	}
	
	public void cargar(String filename) {
		
		File f = new File(filename);
		try(BufferedReader bf = new BufferedReader(new FileReader(filename))) {
			pokemones.clear();
			this.reset();
			String s = "";
			while((s=bf.readLine())!=null) {
				System.out.println(s);
				String[] ar = s.split(" ");
				boolean b = (ar[1] == "true")? true : false;
				pokemones.put(ar[0], b);
				if(b) { this.marcar(ar[0]) ;
					System.out.println("marcando " + ar[0]);
				}
			}	
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public void reset() {
		File f = new File(ficheroCarga);
		try (BufferedReader bf = new BufferedReader(new FileReader(f))){
			pokemones.clear();
			
			String s = "";
			while((s=bf.readLine())!=null) {
				pokemones.put(s,false);
			}
			this.actualizarLista();
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public void marcar(String s) {
		pokemones.put(s, true);
		actualizarLista();
	}

	private void actualizarLista() {
		ArrayList<Pair<String,Boolean>> l = new ArrayList<Pair<String,Boolean>>();
		for(Entry<String,Boolean> e : pokemones.entrySet()) {
			l.add(new Pair<String,Boolean>(e.getKey(),e.getValue()));
		}
		for(Observer o : observadores) {
			o.actualizaGUI(l);
		}
	}
	
	public void save(String filename) {
		File f = new File(filename);
		try ( FileOutputStream fout = new FileOutputStream(f,false)){
			for(Entry<String,Boolean> e : pokemones.entrySet()) {
				String pk = e.getKey();
				fout.write(pk.getBytes());
				fout.write(' ');
				if((boolean) e.getValue() == true) {
					fout.write("true".getBytes());
				}
				else {
					fout.write("false".getBytes());
				}
				fout.write("\n".getBytes());
			}
			
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	public void desmarcar(String s) {
		String name = s.replace("*", "");
		name.trim();
		pokemones.put(name,false);
		actualizarLista();
	}
	
	@Override
	public void addObserver(Observer o) {
		// TODO Auto-generated method stub
		observadores.add(o);
	}

	@Override
	public void removeObserver(Observer o) {
		// TODO Auto-generated method stub
		observadores.remove(o);
	}

}

package lab.cleaning;

import java.util.List;

import org.apache.logging.log4j.Level;
import org.apache.logging.log4j.core.config.Configurator;


public class CleaningBot {

	public static void main(String[] args) {
		new CleaningBot().run();
	}
	
	/**
	 * Možno upravit pro testování
	 */
	public void run() {
		//Set proper level for testing
		Configurator.setRootLevel(Level.ALL);
		clean( new Shelf(20),generateMess());
	}

	/**
	 * Vytvořte kolekci 10 náhodných krabic
	 * 
	 * */
	public List<Box> generateMess(){
		//TODO:
		return null;
	}
	
	/**
	 * Metoda voží krabice do poličky s použitím metody insert.
	 * 
	 * Zalogujte do správné úrovně informaci o tom, že se začalo uklízet
	 * a kolik krabic se uklízí.
	 * 
	 * Pokud dojde k vyjímce zalogujte vyjímku do sprvné úrovně.
	 * Zajistěte aby se hláška vyjímky sestavil jen v případě,
	 * že se bude opravdu tisknout.  
	 * 
	 * @param shelf - poička do které se vkladají krabice
	 * @param boxs - seznam krabic
	 */
	public void clean(Shelf shelf, List<Box> boxs){
		//TODO:
	}
}

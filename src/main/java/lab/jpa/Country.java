package lab.jpa;

import lab.Tools;

/**
 * Vytvořte ze třídy platnou entitu (entitní třídu) za použití anotací a knihovny lombok
 * Třída bude mít
 * - konstruktor bez parametrů
 * - gettry settry pro všechny instanční proměnné
 * - metodu toString
 * - nezapomeňte na ID
 */
//TODO:
public class Country {

	private Long id;
	private String name;
		
	public static Country generate() {
		Country c = new Country();
		c.name = Tools.randomCountry();
		return c;
	}
}

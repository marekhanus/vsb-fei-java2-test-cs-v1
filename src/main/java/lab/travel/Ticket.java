package lab.travel;

import java.time.LocalDateTime;

import lab.Tools;

/**
 * Třídu pomocí knihovny lombok rozšiřte o:
 * - gettry a settry pro všechny instanční proměnné
 * - výpis pomocí metody to string
 * - metodu hashcode
 * - metodu equals
 */

//TODO:
public class Ticket {

	private String name;
	private int price;
	private LocalDateTime time;
	
	public Ticket(String name, int price, LocalDateTime time) {
		this.name = name;
		this.price = price;
		this.time = time;
	}
	
	public static Ticket generate() {
		return new Ticket(Tools.randomFullName(), Tools.RANDOM.nextInt(100, 500), Tools.randomDateTimeInFuture());
	}
	
}

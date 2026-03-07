package ud6_2zatia;

import java.util.ArrayList;

public class UD6_SORTA1_ARIKETA2 {
	
	private ArrayList<Punto> zerrenda=new ArrayList<Punto>();
	
	public UD6_SORTA1_ARIKETA2() {
		zerrenda=new ArrayList<>();
	
		zerrenda.add(new Punto(1, 2));
		zerrenda.add(new Punto(6, 4));
		zerrenda.add(new Punto(-3, 6));

	}
	
	public  UD6_SORTA1_ARIKETA2(ArrayList<Punto> zerrenda) {
		this.zerrenda=zerrenda;
	}
	
	public void bistaratu() {
		for(Punto p:zerrenda) {
			p.toString();
		}
	}
	
	public ArrayList<Punto> alderantzikoOrdenan() {
		
	}
 	
	

}

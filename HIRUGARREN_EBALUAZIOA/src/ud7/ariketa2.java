package ud7;

import java.util.ArrayList;

public class ariketa2 {
		
		public static void main(String[] args) {
			
			ArrayList<String> zerrenda=new ArrayList<String>();
			zerrenda.add("Kaixo");
			zerrenda.add("nire izena");
			zerrenda.add("Ashley da");
			zerrenda.add("eta hemeretzi urte ditut");
			
			String esaldiLuzeena="";
			
			for(int i=0; i<zerrenda.size(); i++) {
				System.out.println(zerrenda.get(i));

				
				if(zerrenda.get(i).length()>esaldiLuzeena.length()) {
					esaldiLuzeena=zerrenda.get(i);
				}
			}
			System.out.println();
			System.out.println("Karaktere gehien dituen esaldia hau da: "+esaldiLuzeena);
	}

}

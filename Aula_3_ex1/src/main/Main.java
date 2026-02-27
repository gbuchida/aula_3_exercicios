package main;

public class Main {

	public static void main(String[] args) {
		System.out.println("Meu nome é Gabirel \n");
		// TODO Auto-generated method stub
		
		monociculo mono1 = new monociculo("shimano \n","azul",1879,"bibibibi" );
		System.out.println("A marca do meu monociculo é " + mono1.getMarca());
		
		Caminhao caminhao2 = new Caminhao("New Holland","azul",1879,"booooh boooh \n");
		System.out.println("E meu caminhao faz "+ caminhao2.getBuzina());
        
		
	}

}

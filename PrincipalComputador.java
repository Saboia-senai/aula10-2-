package aula10parte2;

public class PrincipalComputador {
	
	public static void main(String[] args) {
		
		Gamer computador1 = new Gamer();
		Home computador2 = new Home();
		
		System.out.println("Computador Gamer:");
		
		computador1.desligar();
		computador1.reiniciar();
		computador1.ligar();
		computador1.carregandoSistema();
		
		System.out.println(" ");
		System.out.println("Computador Home:");
		
		computador2.desligar();
		computador2.reiniciar();
		computador2.ligar();
		computador2.carregandoSistema();
		
		
	}

}

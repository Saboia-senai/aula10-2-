package aula10parte2;

public class PrincipalFuncionario {
	
	public static void main(String[] args) {
			
		    Jornada funcionario1 = new Jornada(1, "Lucas", "99812-3456", 201, "Rua das Flores", 250.0, 160);
		    
		    Horista funcionario2 = new Horista(2, "Mariana", "99678-4321", 202, "Rua dos Limoeiros", 80.0, 120);
		    
		    PessoaJuridica funcionario3 = new PessoaJuridica(3, "TechVision Ltda", "99456-7890", 203, "Av. Paulista", 150000.0, 3200.0);
		

	
		System.out.println(funcionario1.getNome() + " - Salário: R$ " + funcionario1.calculoSalario());
		System.out.println(funcionario2.getNome() + " - Salário: R$ " + funcionario2.calculoSalario());
		System.out.println(funcionario3.getNome() + " - Salário: R$ " + funcionario3.calculoSalario());
	}	

}
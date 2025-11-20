package CadastroEGerenciamentoDeImoveis;

public class Main {

	public static void main(String[] args) {
		
		Imovel casa = new Casa("Rua Lima Verde, 123", 80, 10000, true);
		Imovel apartamento = new Apartamento("Rua Itapuara, 15", 70, 140000, 6, false);
		Imovel terreno = new Terreno("Rua Bastiana, 456", 150, 1350000, false);
		Imovel salaComercial = new SalaComercial("Centro, 70", 40, 220000, true);
		
		System.out.println("=== Detalhes da Casa ===");
		casa.exibirDetalhes();
		casa.exibirDetalhes(true);
		casa.exibirDetalhes(true, true);
		
		System.out.println("\n=== Detalhes do Apartamento ===");
		apartamento.exibirDetalhes(true, true);
		
		System.out.println("\n=== Detalhes do Terreno ===");
		terreno.exibirDetalhes(true, true);
		
		System.out.println("\n=== Detalhes da Sala Comercial ===");
		salaComercial.exibirDetalhes(true, true);
		
		
		

	}

}

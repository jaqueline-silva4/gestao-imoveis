package CadastroEGerenciamentoDeImoveis;

public class Casa extends Imovel {
	
	private boolean temQuintal;

	public Casa(String endereco, double area, double valorBase, boolean temQuintal) {
		super(endereco, area, valorBase);
		
		this.temQuintal = temQuintal;
		
	}

	public boolean isTemQuintal() {
		return this.temQuintal;
	}
	
	@Override
	public double calcularValorFinal() {
		if(this.temQuintal == true) {
			valorBase = valorBase * 1.10;
		}
		return valorBase;
	}
	
	

	
	
	

}

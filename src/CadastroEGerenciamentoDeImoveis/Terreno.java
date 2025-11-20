package CadastroEGerenciamentoDeImoveis;

public class Terreno extends Imovel{
	
	private boolean permiteConstruir;

	public Terreno(String endereco, double area, double valorBase, boolean permiteConstruir) {
		super(endereco, area, valorBase);
		
		this.permiteConstruir = permiteConstruir;
	}

	public boolean isPermiteConstruir() {
		return this.permiteConstruir;
	}
	
	@Override
	public double calcularValorFinal() {
		if(this.permiteConstruir == false) {
			valorBase = valorBase * 0.80;
		} 
		return valorBase;
	}
	


	
	
	
	

}

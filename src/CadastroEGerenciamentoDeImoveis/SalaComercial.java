package CadastroEGerenciamentoDeImoveis;

public class SalaComercial extends Imovel{
	
	private boolean TemEstacionamento;

	public SalaComercial(String endereco, double area, double valorBase, boolean temEstacionamento) {
		super(endereco, area, valorBase);
		
		this.TemEstacionamento = temEstacionamento;
		
	}

	public boolean isTemEstacionamento() {
		return this.TemEstacionamento;
	}
	
	@Override
	public double calcularValorFinal() {
		if(this.TemEstacionamento == true) {
			valorBase = valorBase * 1.05;
		} 
		return valorBase;
	}
	
	
	
	
	
	

}

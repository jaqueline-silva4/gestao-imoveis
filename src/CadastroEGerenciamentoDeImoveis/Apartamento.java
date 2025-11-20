package CadastroEGerenciamentoDeImoveis;

public class Apartamento extends Imovel {
	
	private int andar;
	private boolean temElevador;
	
	public Apartamento(String endereco, double area, double valorBase, int andar, boolean temElevador) {
		super(endereco, area, valorBase);
		
		setAndar(andar);
		this.temElevador = temElevador;
		
	}

	public int getAndar() {
		return this.andar;
	}

	public void setAndar(int andar) {
		if(andar > 0) {
			this.andar = andar;
		} else {
			System.out.println("Número do andar inválido!");
		}
	}

	public boolean isTemElevador() {
		return this.temElevador;
	}
	
	@Override
	public double calcularValorFinal() {
		if(andar > 5 && temElevador == false) {
			valorBase = valorBase * 0.85;
		} 
		return valorBase;
	}

	
	
	

}

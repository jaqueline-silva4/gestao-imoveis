package CadastroEGerenciamentoDeImoveis;

public abstract class Imovel {
	
	protected String endereco;
	protected double area;
	protected double valorBase;
	
	public Imovel(String endereco, double area, double valorBase) {
		
		setEndereco(endereco);
		setArea(area);
		setValorBase(valorBase);
	}

	public String getEndereco() {
		return this.endereco;
	}

	public void setEndereco(String endereco) {
		if(endereco != null && !endereco.isEmpty()) {
			this.endereco = endereco;
		} else {
			System.out.println("Endereço inválido!");
		}
	}

	public double getArea() {
		return this.area;
	}

	public void setArea(double area) {
		if(area > 0) {
			this.area = area;
		} else {
			System.out.println("Área inválida!");
		}
	}

	public double getValorBase() {
		return this.valorBase;
	}

	public void setValorBase(double valorBase) {
		if(valorBase > 0) {
			this.valorBase = valorBase;
		} else {
			System.out.println("Valor Base inválido!");
		}
	}
	
	public abstract double calcularValorFinal();
	
	
	public void exibirDetalhes() {
		System.out.println("\nEndereço: " + endereco);
		System.out.println("Área: " + area);
	}
	
	public void exibirDetalhes(boolean detalhesCompletos) {
		exibirDetalhes();
		if(detalhesCompletos == true) {
			System.out.println("Valor Base: " + valorBase);
		}
	}
	
	public void exibirDetalhes(boolean detalhesCompletos, boolean incluirValorFinal) {
		exibirDetalhes(detalhesCompletos);
		if(detalhesCompletos == true && incluirValorFinal == true) {
			System.out.println("Valor Final: " + calcularValorFinal());
		}
	}



	
	
	
	

}

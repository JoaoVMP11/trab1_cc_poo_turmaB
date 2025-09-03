package trab1poo;

public class Gato extends Animal {
	private String cor;


	public String emitirSom() {

		return "miau";
	}

	
	public String alimentar() {

		return "comida de gato";
	}


	public String getCor() {
		return cor;
	}


	public void setCor(String cor) {
		this.cor = cor;
	}
	
	
	

}

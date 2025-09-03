package trab1poo;

public class Cachorro extends Animal {
	private String raca;

	public String emitirSom() {

		return "Latido";
	}

	public String alimentar() {

		return "racao";
	}

	public String getRaca() {
		return raca;
	}

	public void setRaca(String raca) {
		this.raca = raca;
	}
	


}

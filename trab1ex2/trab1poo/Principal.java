package trab1poo;

public class Principal {

		public static void main(String[] args) {
			
			Cachorro c1 = new Cachorro();
			c1.setNome("Bob");
			c1.setIdade(7);
			c1.setPeso(23.0);
			c1.setHabitat("domestico");
			c1.setRaca("vira lata");
			System.out.println(c1.getNome());
			System.out.println(c1.emitirSom());
			System.out.println(c1.alimentar());

			System.out.println("\n");
			
			Gato g1 = new Gato();
			g1.setNome("xaninho");
			g1.setIdade(9);
			g1.setPeso(14.7);
			g1.setHabitat("domestico");
			g1.setCor("laranja");
			System.out.println(g1.getNome());
			System.out.println(g1.emitirSom());
			System.out.println(g1.alimentar());
			
			System.out.println("\n");
			
			Leao l1 = new Leao();
			l1.setNome("mufasa");
			l1.setIdade(18);
			l1.setPeso(86.7);
			l1.setHabitat("savana");
			l1.setTamanhoJuba(30.0);
			System.out.println(l1.getNome());
			System.out.println(l1.emitirSom());
			System.out.println(l1.alimentar());
			
		}
}

package Exe1;

public class Principal {

	public static void main(String[] args) {

		AeroPorto aeroportoSP = new AeroPorto("São Paulo/GRU");
		Voo voo543 = new Voo("JJ543", "Paris");

		System.out.println("Voo: " + voo543.getNumeroVoo() + " | Destino: " + voo543.getDestino());
		voo543.atrasar(45);

		aeroportoSP.despacharBagagem("Carlos Silva");

		voo543.alterarPortao("B-12");

		Time timeCasa = new Time("Cruzeiro", "Fernando Seabra");

		Time timeFora = new Time("Atlético-MG", "Gabriel Milito");

		Partida classico = new Partida(timeCasa.getNomeTime(), timeFora.getNomeTime());

		Jogador atacante = new Jogador("Dinenno", "Centroavante");

		Jogador meioCampo = new Jogador("Matheus Pereira", "Meio-campista");

		Bola bola = new Bola("Branca");

		timeCasa.contratarJogador("Lucas Romero");

		atacante.passarABola(meioCampo.getNome());

		bola.chutar(meioCampo.getNome());

		classico.registrarGol(timeCasa.getNomeTime());

		classico.registrarGol(timeFora.getNomeTime());

		Culinaria boloCenoura = new Culinaria("Bolo de Cenoura", 60);

		Forno fornoEletrico = new Forno("Brastemp", 0);

		boloCenoura.ingredientes();
		fornoEletrico.ajustarTemperatura(180);
	}

}
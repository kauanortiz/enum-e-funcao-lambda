package app;
import model.Disponibilidade;
import model.Hotel;
import model.Quarto;
import model.Tipo;
import utils.ComparadorPorPreco;

public class Main {

	public static void main(String[] args) {

		Hotel hotel = new Hotel();
		
		Quarto q1 = new Quarto(101);
		q1.setValorDiaria(120);
		q1.setTipo(Tipo.SIMPLES);
		q1.setDisponibilidade(Disponibilidade.INDISPONIVEL);
		
		Quarto q2 = new Quarto(102);
		q2.setValorDiaria(110);
		q2.setTipo(Tipo.SIMPLES);
		q2.setDisponibilidade(Disponibilidade.DISPONIVEL);
		
		hotel.setQuartos(q1);
		hotel.setQuartos(q2);
		
		hotel.getQuartos().sort((judas, tome) -> Double.compare(judas.getValorDiaria(), tome.getValorDiaria()));

		for(Quarto q : hotel.getQuartos()) {
			System.out.println(q.getValorDiaria());
			
		}
		
		
	}

}

package model;

import java.util.ArrayList;
import java.util.List;

public class Hotel {

	private List<Quarto> quartos;

	public Hotel() {
		this.quartos = new ArrayList<>();
	}

	public List<Quarto> getQuartos() {
		return quartos;
	}

	public void setQuartos(Quarto quarto) {
		this.quartos.add(quarto);
	}

}

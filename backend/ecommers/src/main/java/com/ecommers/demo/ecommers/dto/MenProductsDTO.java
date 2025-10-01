package com.ecommers.demo.ecommers.dto;

import java.util.List;

public class MenProductsDTO {
    private List<MenProductDTO> tractPats;
    private List<MenProductDTO> mensJeens;
    private List<MenProductDTO> mensCargo;
	public List<MenProductDTO> getTractPats() {
		return tractPats;
	}
	public void setTractPats(List<MenProductDTO> tractPats) {
		this.tractPats = tractPats;
	}
	public List<MenProductDTO> getMensJeens() {
		return mensJeens;
	}
	public void setMensJeens(List<MenProductDTO> mensJeens) {
		this.mensJeens = mensJeens;
	}
	public List<MenProductDTO> getMensCargo() {
		return mensCargo;
	}
	public void setMensCargo(List<MenProductDTO> mensCargo) {
		this.mensCargo = mensCargo;
	}
	@Override
	public String toString() {
		return "MenProductsDTO [tractPats=" + tractPats + ", mensJeens=" + mensJeens + ", mensCargo=" + mensCargo + "]";
	}
	public MenProductsDTO(List<MenProductDTO> tractPats, List<MenProductDTO> mensJeens, List<MenProductDTO> mensCargo) {
		super();
		this.tractPats = tractPats;
		this.mensJeens = mensJeens;
		this.mensCargo = mensCargo;
	}

  public MenProductsDTO() {}
}

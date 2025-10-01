package com.ecommers.demo.ecommers.dto;

import java.util.List;

public class WomenProductsDTO {
    private List<WomenProductDTO> kurtis;
    private List<WomenProductDTO> sarees;
    private List<WomenProductDTO> tops;
	public List<WomenProductDTO> getKurtis() {
		return kurtis;
	}
	public void setKurtis(List<WomenProductDTO> kurtis) {
		this.kurtis = kurtis;
	}
	public List<WomenProductDTO> getSarees() {
		return sarees;
	}
	public void setSarees(List<WomenProductDTO> sarees) {
		this.sarees = sarees;
	}
	public List<WomenProductDTO> getTops() {
		return tops;
	}
	public void setTops(List<WomenProductDTO> tops) {
		this.tops = tops;
	}
	@Override
	public String toString() {
		return "WomenProductsDTO [getClass()=" + getClass() + ", hashCode()=" + hashCode() + ", toString()="
				+ super.toString() + "]";
	}
	public WomenProductsDTO(List<WomenProductDTO> kurtis, List<WomenProductDTO> sarees, List<WomenProductDTO> tops) {
		super();
		this.kurtis = kurtis;
		this.sarees = sarees;
		this.tops = tops;
	}

   public WomenProductsDTO() {
	
}
}
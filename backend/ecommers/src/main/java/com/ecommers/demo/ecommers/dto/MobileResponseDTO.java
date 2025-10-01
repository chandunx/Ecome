package com.ecommers.demo.ecommers.dto;

import java.util.List;

public class MobileResponseDTO {
    private List<MobileDTO> mobiles;

	public List<MobileDTO> getMobiles() {
		return mobiles;
	}

	public void setMobiles(List<MobileDTO> mobiles) {
		this.mobiles = mobiles;
	}

	@Override
	public String toString() {
		return "MobileResponseDTO [mobiles=" + mobiles + "]";
	}

	public MobileResponseDTO(List<MobileDTO> mobiles) {
		super();
		this.mobiles = mobiles;
	}
public MobileResponseDTO() {}
    
}
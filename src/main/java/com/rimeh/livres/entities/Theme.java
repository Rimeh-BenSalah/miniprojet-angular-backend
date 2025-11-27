package com.rimeh.livres.entities;

import java.util.List;



import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
//import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@Entity
public class Theme {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long idThe;
	private String nomThe;
	@JsonIgnore
	@OneToMany(mappedBy = "theme")
	private List<Livre> livres;
	
	public Theme(String nomThe) {
		super();
		this.nomThe = nomThe;
	}

	public Theme() {
		super();
		// TODO Auto-generated constructor stub
	}


}

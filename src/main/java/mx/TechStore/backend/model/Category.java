package mx.TechStore.backend.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;

	@Entity
	public class Category {
		@Id
		@GeneratedValue(strategy = GenerationType.IDENTITY)
		private int id;

		@NotBlank(message = "El nombre es obligatorio y de minimo 3 caracteres")
		private String name;
	};


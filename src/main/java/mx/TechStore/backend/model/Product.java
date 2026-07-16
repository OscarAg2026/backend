package mx.TechStore.backend.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

@Entity
public class Product {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	@NotBlank(message = "El nombre es obligatorio y de minimo 3 caracteres")
	@Size(min = 3, message = "El nombre debe tener al menos 3 caracteres")
	private String name;

	@DecimalMin(value = "0.01", inclusive = false, message = "El precio debe ser mayor a 0 ")
	private BigDecimal price;

	@Min(value = 0, message = "La cantidad debe ser mayor o igual a 0 ")
	private int quantity;

	@Pattern(regexp = "^[A-Z]{3}-\\d{4}$", message = "El código debe tener el formato SKU (AAA1234)")
	@Column(unique = true)
	private String code;

	@ManyToOne
	private Category category;
}

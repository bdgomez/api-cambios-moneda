package apimonedas.api.dominio;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@IdClass(CambioMonedaId.class)
@Table(name = "CambioMoneda")
public class CambioMoneda {

	@Id
	@ManyToOne
	@JoinColumn(name = "IdMoneda", referencedColumnName = "Id", nullable = false)
	private Moneda moneda;

	@Id
	@Column(name = "Fecha", nullable = false)
	private LocalDate fecha;

	@Column(name = "Cambio", nullable = false)
	private double valor;

	public CambioMoneda() {
	}

	public CambioMoneda(Moneda moneda, LocalDate fecha, double valor) {
		this.moneda = moneda;
		this.fecha = fecha;
		this.valor = valor;
	}

	public Moneda getMoneda() {
		return moneda;
	}

	public void setMoneda(Moneda moneda) {
		this.moneda = moneda;
	}

	public LocalDate getFecha() {
		return fecha;
	}

	public void setFecha(LocalDate fecha) {
		this.fecha = fecha;
	}

	public double getValor() {
		return valor;
	}

	public void setValor(double valor) {
		this.valor = valor;
	}

}

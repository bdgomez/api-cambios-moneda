package apimonedas.api.dominio;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

// Clave primaria compuesta de CambioMoneda: (IdMoneda, Fecha)
public class CambioMonedaId implements Serializable {

	private static final long serialVersionUID = 1L;

	// Los nombres deben coincidir con los atributos @Id de la entidad CambioMoneda
	private int moneda;
	private LocalDate fecha;

	public CambioMonedaId() {
	}

	public CambioMonedaId(int moneda, LocalDate fecha) {
		this.moneda = moneda;
		this.fecha = fecha;
	}

	public int getMoneda() {
		return moneda;
	}

	public void setMoneda(int moneda) {
		this.moneda = moneda;
	}

	public LocalDate getFecha() {
		return fecha;
	}

	public void setFecha(LocalDate fecha) {
		this.fecha = fecha;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		CambioMonedaId otro = (CambioMonedaId) o;
		return moneda == otro.moneda && Objects.equals(fecha, otro.fecha);
	}

	@Override
	public int hashCode() {
		return Objects.hash(moneda, fecha);
	}

}

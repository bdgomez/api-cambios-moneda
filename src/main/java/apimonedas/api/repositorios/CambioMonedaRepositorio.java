package apimonedas.api.repositorios;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import apimonedas.api.dominio.CambioMoneda;
import apimonedas.api.dominio.CambioMonedaId;

@Repository
public interface CambioMonedaRepositorio extends JpaRepository<CambioMoneda, CambioMonedaId> {

	@Query("SELECT c FROM CambioMoneda c " +
			"WHERE c.moneda.id = :idMoneda " +
			"AND c.fecha BETWEEN :desde AND :hasta " +
			"ORDER BY c.fecha ASC")
	List<CambioMoneda> listarPorPeriodo(@Param("idMoneda") int idMoneda,
			@Param("desde") LocalDate desde,
			@Param("hasta") LocalDate hasta);

}

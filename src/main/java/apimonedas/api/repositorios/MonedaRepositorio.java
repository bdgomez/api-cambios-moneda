package apimonedas.api.repositorios;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import apimonedas.api.dominio.Moneda;

@Repository
public interface MonedaRepositorio extends JpaRepository<Moneda, Integer> {

	// Spring genera la consulta a partir del nombre del metodo
	Optional<Moneda> findFirstBySigla(String sigla);

}

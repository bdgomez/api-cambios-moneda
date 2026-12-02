package apimonedas.api.controladores;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import apimonedas.api.dominio.CambioMoneda;
import apimonedas.api.dominio.Moneda;
import apimonedas.api.dominio.dtos.PeriodoDto;
import apimonedas.api.repositorios.CambioMonedaRepositorio;
import apimonedas.api.repositorios.MonedaRepositorio;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/monedas")
public class MonedaControlador {

	@Autowired
	private MonedaRepositorio repositorio;

	@Autowired
	private CambioMonedaRepositorio cambioRepositorio;

	// ===== CRUD =====

	@GetMapping("/listar")
	public List<Moneda> listar() {
		return repositorio.findAll();
	}

	@GetMapping("/obtener/{id}")
	public Moneda obtener(@PathVariable int id) {
		return repositorio.findById(id).orElseThrow(
				() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No existe la moneda con id " + id));
	}

	@PostMapping("/agregar")
	public Moneda agregar(@RequestBody Moneda moneda) {
		moneda.setId(0); // id 0 = registro nuevo; la base de datos asigna el consecutivo
		return repositorio.save(moneda);
	}

	@PutMapping("/modificar")
	public Moneda modificar(@RequestBody Moneda moneda) {
		Moneda existente = repositorio.findById(moneda.getId()).orElseThrow(
				() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
						"No existe la moneda con id " + moneda.getId()));
		// Si no se envia imagen, se conserva la que ya tenia
		if (moneda.getImagen() == null) {
			moneda.setImagen(existente.getImagen());
		}
		return repositorio.save(moneda);
	}

	@DeleteMapping("/eliminar/{id}")
	public Map<String, String> eliminar(@PathVariable int id) {
		Moneda existente = repositorio.findById(id).orElseThrow(
				() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No existe la moneda con id " + id));
		repositorio.delete(existente);
		return Map.of("mensaje", "Moneda eliminada correctamente");
	}

	// ===== Cambios de una moneda en un periodo =====

	// Version del enunciado: los datos viajan en el cuerpo (body) de la solicitud
	// GET /api/monedas/listarporperiodo
	// { "desde": "2018-01-01", "hasta": "2018-06-01", "sigla": "COP" }
	// (en lugar de "sigla" tambien se puede enviar "idMoneda": 35)
	@GetMapping("/listarporperiodo")
	public List<CambioMoneda> listarPorPeriodo(@RequestBody PeriodoDto solicitud) {
		Moneda moneda = buscarMoneda(solicitud.idMoneda(), solicitud.sigla());
		validarFechas(solicitud.desde(), solicitud.hasta());
		return cambioRepositorio.listarPorPeriodo(moneda.getId(), solicitud.desde(), solicitud.hasta());
	}

	// Version alternativa que se puede probar desde el navegador:
	// GET /api/monedas/listarporperiodo/35?desde=2018-01-01&hasta=2018-06-01
	@GetMapping("/listarporperiodo/{idMoneda}")
	public List<CambioMoneda> listarPorPeriodo(@PathVariable int idMoneda,
			@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate desde,
			@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate hasta) {
		Moneda moneda = buscarMoneda(idMoneda, null);
		validarFechas(desde, hasta);
		return cambioRepositorio.listarPorPeriodo(moneda.getId(), desde, hasta);
	}

	private Moneda buscarMoneda(Integer idMoneda, String sigla) {
		if (idMoneda != null) {
			return repositorio.findById(idMoneda).orElseThrow(
					() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
							"No existe la moneda con id " + idMoneda));
		}
		if (sigla != null && !sigla.isBlank()) {
			return repositorio.findFirstBySigla(sigla.trim()).orElseThrow(
					() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
							"No existe una moneda con la sigla " + sigla));
		}
		throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Debe indicar 'idMoneda' o 'sigla'");
	}

	private void validarFechas(LocalDate desde, LocalDate hasta) {
		if (desde == null || hasta == null) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Debe indicar las fechas 'desde' y 'hasta'");
		}
		if (desde.isAfter(hasta)) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
					"La fecha 'desde' no puede ser posterior a la fecha 'hasta'");
		}
	}

}

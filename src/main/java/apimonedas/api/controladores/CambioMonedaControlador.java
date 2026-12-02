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
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import apimonedas.api.dominio.CambioMoneda;
import apimonedas.api.dominio.CambioMonedaId;
import apimonedas.api.dominio.Moneda;
import apimonedas.api.repositorios.CambioMonedaRepositorio;
import apimonedas.api.repositorios.MonedaRepositorio;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/cambios")
public class CambioMonedaControlador {

	@Autowired
	private CambioMonedaRepositorio repositorio;

	@Autowired
	private MonedaRepositorio monedaRepositorio;

	@GetMapping("/listar")
	public List<CambioMoneda> listar() {
		return repositorio.findAll();
	}

	// El registro se identifica por la moneda y la fecha
	// GET /api/cambios/obtener/35/2018-01-01
	@GetMapping("/obtener/{idMoneda}/{fecha}")
	public CambioMoneda obtener(@PathVariable int idMoneda,
			@PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha) {
		return buscar(idMoneda, fecha);
	}

	// POST /api/cambios/agregar
	// { "moneda": {"id": 35}, "fecha": "2018-01-01", "valor": 1926.83 }
	@PostMapping("/agregar")
	public CambioMoneda agregar(@RequestBody CambioMoneda cambio) {
		cambio.setMoneda(resolverMoneda(cambio));
		validarFecha(cambio);
		CambioMonedaId id = new CambioMonedaId(cambio.getMoneda().getId(), cambio.getFecha());
		if (repositorio.findById(id).isPresent()) {
			throw new ResponseStatusException(HttpStatus.CONFLICT,
					"Ya existe un cambio para esa moneda en esa fecha. Use el método PUT para modificarlo");
		}
		return repositorio.save(cambio);
	}

	@PutMapping("/modificar")
	public CambioMoneda modificar(@RequestBody CambioMoneda cambio) {
		cambio.setMoneda(resolverMoneda(cambio));
		validarFecha(cambio);
		buscar(cambio.getMoneda().getId(), cambio.getFecha()); // lanza 404 si no existe
		return repositorio.save(cambio);
	}

	@DeleteMapping("/eliminar/{idMoneda}/{fecha}")
	public Map<String, String> eliminar(@PathVariable int idMoneda,
			@PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha) {
		CambioMoneda existente = buscar(idMoneda, fecha);
		repositorio.delete(existente);
		return Map.of("mensaje", "Cambio eliminado correctamente");
	}

	private CambioMoneda buscar(int idMoneda, LocalDate fecha) {
		return repositorio.findById(new CambioMonedaId(idMoneda, fecha)).orElseThrow(
				() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
						"No existe un cambio para la moneda " + idMoneda + " en la fecha " + fecha));
	}

	private Moneda resolverMoneda(CambioMoneda cambio) {
		if (cambio.getMoneda() == null) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
					"Debe indicar la moneda, por ejemplo: \"moneda\": {\"id\": 1}");
		}
		return monedaRepositorio.findById(cambio.getMoneda().getId()).orElseThrow(
				() -> new ResponseStatusException(HttpStatus.BAD_REQUEST,
						"No existe la moneda con id " + cambio.getMoneda().getId()));
	}

	private void validarFecha(CambioMoneda cambio) {
		if (cambio.getFecha() == null) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
					"Debe indicar la fecha con formato aaaa-mm-dd, por ejemplo: \"fecha\": \"2018-01-01\"");
		}
	}

}

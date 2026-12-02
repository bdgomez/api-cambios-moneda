package apimonedas.api.controladores;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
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

import apimonedas.api.dominio.Moneda;
import apimonedas.api.dominio.Pais;
import apimonedas.api.repositorios.MonedaRepositorio;
import apimonedas.api.repositorios.PaisRepositorio;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/paises")
public class PaisControlador {

	@Autowired
	private PaisRepositorio repositorio;

	@Autowired
	private MonedaRepositorio monedaRepositorio;

	@GetMapping("/listar")
	public List<Pais> listar() {
		return repositorio.findAll();
	}

	@GetMapping("/obtener/{id}")
	public Pais obtener(@PathVariable int id) {
		return repositorio.findById(id).orElseThrow(
				() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No existe el país con id " + id));
	}

	@PostMapping("/agregar")
	public Pais agregar(@RequestBody Pais pais) {
		pais.setId(0);
		pais.setMoneda(resolverMoneda(pais));
		return repositorio.save(pais);
	}

	@PutMapping("/modificar")
	public Pais modificar(@RequestBody Pais pais) {
		Pais existente = repositorio.findById(pais.getId()).orElseThrow(
				() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
						"No existe el país con id " + pais.getId()));
		pais.setMoneda(resolverMoneda(pais));
		// Si no se envian el mapa o la bandera, se conservan los que ya tenia
		if (pais.getMapa() == null) {
			pais.setMapa(existente.getMapa());
		}
		if (pais.getBandera() == null) {
			pais.setBandera(existente.getBandera());
		}
		return repositorio.save(pais);
	}

	@DeleteMapping("/eliminar/{id}")
	public Map<String, String> eliminar(@PathVariable int id) {
		Pais existente = repositorio.findById(id).orElseThrow(
				() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No existe el país con id " + id));
		repositorio.delete(existente);
		return Map.of("mensaje", "País eliminado correctamente");
	}

	// Verifica que la moneda enviada ({"moneda": {"id": 35}}) exista y la devuelve completa
	private Moneda resolverMoneda(Pais pais) {
		if (pais.getMoneda() == null) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
					"Debe indicar la moneda del país, por ejemplo: \"moneda\": {\"id\": 1}");
		}
		return monedaRepositorio.findById(pais.getMoneda().getId()).orElseThrow(
				() -> new ResponseStatusException(HttpStatus.BAD_REQUEST,
						"No existe la moneda con id " + pais.getMoneda().getId()));
	}

}

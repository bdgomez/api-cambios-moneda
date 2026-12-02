package apimonedas.api.controladores;

import java.util.Map;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

// Convierte los errores de la base de datos en respuestas HTTP claras
@RestControllerAdvice
public class ManejadorErrores {

	@ExceptionHandler(DataIntegrityViolationException.class)
	public ResponseEntity<Map<String, String>> integridad(DataIntegrityViolationException ex) {
		return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("error",
				"La operación viola una restricción de la base de datos: el registro está duplicado, "
						+ "le faltan datos obligatorios o tiene registros relacionados."));
	}

}

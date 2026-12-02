package apimonedas.api.dominio.dtos;

import java.time.LocalDate;

// Datos de la solicitud "listar cambios por periodo".
// Se puede identificar la moneda por idMoneda o por sigla (basta con uno de los dos).
public record PeriodoDto(LocalDate desde, LocalDate hasta, String sigla, Integer idMoneda) {
}

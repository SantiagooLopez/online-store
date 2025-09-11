package com.arquitectura.bookshop.Application.Ports.Input;

import java.time.Instant;
import java.util.List;
import java.util.Map;

/**
 * Caso de uso para consultar el historial de órdenes de un usuario.
 */
public interface HistorialUseCase {

    /**
     * Obtiene las órdenes de un usuario en un rango de fechas.
     *
     * @param userId id del usuario
     * @param from fecha inicial (inclusive)
     * @param to fecha final (inclusive)
     * @return lista de mapas con datos básicos de cada orden
     */
    List<Map<String,Object>> listarOrdenesDeUsuario(Long userId, Instant from, Instant to);
}

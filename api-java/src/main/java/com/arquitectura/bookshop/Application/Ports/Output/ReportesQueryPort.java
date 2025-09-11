package com.arquitectura.bookshop.Application.Ports.Output;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Map;

public interface ReportesQueryPort {

    // --- Núcleo por rango de fechas ---
    List<Map<String, Object>> ventasPorDia(Instant from, Instant to);
    List<Map<String, Object>> topLibrosVendidos(Instant from, Instant to, int limit);
    BigDecimal totalVendido(Instant from, Instant to);

    // --- Inventario ---
    List<Map<String, Object>> stockBajo(int umbral);

    // --- Conveniencia (compatibilidad con lo que ya tenías nombrado) ---
    List<Map<String, Object>> ventasPorPeriodo(Instant from, Instant to);  // alias de ventasPorDia
    List<Map<String, Object>> topLibros(int limit);                        // top global (sin fechas)
    List<Map<String, Object>> inventarioBajo(int threshold);               // alias de stockBajo
}
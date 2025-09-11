package com.arquitectura.bookshop.Application.Ports.Input;

import java.time.Instant;
import java.util.List;
import java.util.Map;

public interface ReporteUseCase {
    List<Map<String, Object>> ventasPorPeriodo(Instant from, Instant to);
    List<Map<String, Object>> topLibros(int limit);
    List<Map<String, Object>> inventarioBajo(int threshold);
}
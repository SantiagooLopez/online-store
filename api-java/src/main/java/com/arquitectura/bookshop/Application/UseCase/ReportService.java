package com.arquitectura.bookshop.Application.UseCase;

import com.arquitectura.bookshop.Application.Ports.Input.ReporteUseCase;
import com.arquitectura.bookshop.Application.Ports.Output.ReportesQueryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class ReportService implements ReporteUseCase {

    private final ReportesQueryPort queries;

    @Override
    public List<Map<String, Object>> ventasPorPeriodo(Instant from, Instant to) {
        return queries.ventasPorPeriodo(from, to);
    }

    @Override
    public List<Map<String, Object>> topLibros(int limit) {
        return queries.topLibros(limit);
    }

    @Override
    public List<Map<String, Object>> inventarioBajo(int threshold) {
        return queries.inventarioBajo(threshold);
    }
}

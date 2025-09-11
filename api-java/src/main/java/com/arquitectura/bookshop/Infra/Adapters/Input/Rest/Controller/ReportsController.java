package com.arquitectura.bookshop.Infra.Adapters.Input.Rest.Controller;

import com.arquitectura.bookshop.Application.Ports.Input.ReporteUseCase;
import com.arquitectura.bookshop.Infra.Adapters.Input.Rest.request.ReportPeriodoRequest;
import com.arquitectura.bookshop.Infra.Adapters.Input.Rest.request.ReportTopRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/reports")
@RequiredArgsConstructor
public class ReportsController {

    private final ReporteUseCase reportes;

    @PostMapping("/sales")
    public List<Map<String,Object>> sales(@RequestBody ReportPeriodoRequest r) {
        return reportes.ventasPorPeriodo(r.getFrom(), r.getTo());
    }

    @GetMapping("/top-books")
    public List<Map<String,Object>> top(@ModelAttribute ReportTopRequest r) {
        return reportes.topLibros(r.getLimit());
    }

    @GetMapping("/low-stock")
    public List<Map<String,Object>> lowStock(@RequestParam(defaultValue = "5") int threshold) {
        return reportes.inventarioBajo(threshold);
    }
}

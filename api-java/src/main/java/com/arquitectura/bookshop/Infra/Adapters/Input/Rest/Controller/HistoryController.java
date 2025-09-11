package com.arquitectura.bookshop.Infra.Adapters.Input.Rest.Controller;

import com.arquitectura.bookshop.Application.Ports.Input.HistorialUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/history")
@RequiredArgsConstructor
public class HistoryController {

    private final HistorialUseCase historial;

    @GetMapping
    public List<Map<String,Object>> list(@RequestParam Long userId,
                                         @RequestParam Instant from,
                                         @RequestParam Instant to){
        return historial.listarOrdenesDeUsuario(userId, from, to);
    }
}

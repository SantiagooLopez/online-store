package com.arquitectura.bookshop.Infra.Adapters.Input.Rest.Controller;

import com.arquitectura.bookshop.Application.Ports.Input.ImportacionUseCase;
import com.arquitectura.bookshop.Infra.Adapters.Input.Rest.request.ImportFromBlobRequest;
import com.arquitectura.bookshop.Infra.Adapters.Input.Rest.response.ImportSummaryResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/imports")
@RequiredArgsConstructor
public class ImportsController {

    private final ImportacionUseCase importacion;

    @PostMapping("/books")
    public ImportSummaryResponse importBooks(@RequestBody ImportFromBlobRequest r) {
        int inserted = importacion.importarLibrosDesdeBlob(r.getContainer(), r.getBlobPath(), r.getFormat());
        return new ImportSummaryResponse(inserted, 0, 0); // simple resumen
    }
}

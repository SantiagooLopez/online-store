package com.arquitectura.bookshop.Infra.Adapters.Input.Rest.response;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ImportSummaryResponse {
    private int inserted;
    private int rejected;
    private int errors;
}

package com.arquitectura.bookshop.Infra.Adapters.Input.Rest.request;

import lombok.Data;

import java.time.Instant;

@Data
public class ReportPeriodoRequest {
    private Instant from;
    private Instant to;
}

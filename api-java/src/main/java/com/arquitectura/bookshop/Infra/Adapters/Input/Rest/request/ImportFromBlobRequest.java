package com.arquitectura.bookshop.Infra.Adapters.Input.Rest.request;

import lombok.Data;

@Data
public class ImportFromBlobRequest {
    private String container;
    private String blobPath;
    private String format; // csv | json
}

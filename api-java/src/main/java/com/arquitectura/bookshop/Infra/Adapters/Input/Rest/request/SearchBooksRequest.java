package com.arquitectura.bookshop.Infra.Adapters.Input.Rest.request;

import lombok.Data;

@Data
public class SearchBooksRequest {
    private String name = "";
    private int page = 0;
    private int size = 20;
    private String author;   // opcional
    private String category; // opcional
    private String sort;
}

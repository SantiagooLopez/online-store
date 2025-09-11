package com.arquitectura.bookshop.Application.Ports.Input;


public interface ImportacionUseCase {
    // format: "csv" o "json"
    int importarLibrosDesdeBlob(String container, String blobPath, String format);
}
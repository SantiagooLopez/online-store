package com.arquitectura.bookshop.Infra.Adapters.Input.Rest.response;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.Instant;
import java.util.List;

@Data
@AllArgsConstructor
public class PagedResponse<T> {
    private List<T> items;
    private int page;
    private int size;
    private int count;
    private Instant timestamp;

    public static <T> PagedResponse<T> of(List<T> items, int page, int size, int count){
        return new PagedResponse<>(items, page, size, count, Instant.now());
    }
}

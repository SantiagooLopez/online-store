package com.arquitectura.bookshop.Application.UseCase;

import com.arquitectura.bookshop.Application.Ports.Input.ImportacionUseCase;
import com.arquitectura.bookshop.Application.Ports.Output.BlobStoragePort;
import com.arquitectura.bookshop.Application.Ports.Output.InventarioRepositoryPort;
import com.arquitectura.bookshop.Application.Ports.Output.LibroRepositoryPort;
import com.arquitectura.bookshop.Domain.Model.Book;
import com.arquitectura.bookshop.Domain.Model.Inventory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.*;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;


/**
 * Import simple (CSV/JSON) solo como ejemplo. Ajusta validaciones/formatos a tu archivo real.
 */
@Service
@RequiredArgsConstructor
public class ImportService implements ImportacionUseCase {

    private final BlobStoragePort blob;
    private final LibroRepositoryPort libros;
    private final InventarioRepositoryPort inventarios;

    @Override
    @Transactional
    public int importarLibrosDesdeBlob(String container, String blobPath, String format) {
        try (InputStream in = blob.getBlob(container, blobPath)) {
            if ("csv".equalsIgnoreCase(format)) {
                return importCsv(in);
            } else if ("json".equalsIgnoreCase(format)) {
                return importJson(in);
            } else {
                throw new IllegalArgumentException("Unsupported format: " + format);
            }
        } catch (IOException e) {
            throw new RuntimeException("Blob read error", e);
        }
    }

    private int importCsv(InputStream in) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8));
        String line;
        int count = 0;
        // header: isbn,title,author,price,stock
        br.readLine(); // skip header
        while ((line = br.readLine()) != null) {
            String[] p = line.split(",", -1);
            if (p.length < 5) continue;
            Book b = new Book();
            b.setIsbn(p[0].trim());
            b.setTitle(p[1].trim());
            b.setDescription(""); // opcional
            b.setPrice(new BigDecimal(p[3].trim()));
            b.setStatus("ACTIVE");
            b = libros.save(b);

            Inventory inv = new Inventory();
            inv.setBookId(b.getId());
            inv.setStock(Integer.parseInt(p[4].trim()));
            inv.setUpdatedAt(java.time.Instant.now());
            inventarios.save(inv);
            count++;
        }
        return count;
    }

    private int importJson(InputStream in) throws IOException {
        // Placeholder simple: lee todo y NO parsea (implementa con tu librería preferida)
        // Retorna 0 para no fallar; reemplaza con JSON parsing real si lo vas a usar.
        String all = new String(in.readAllBytes(), StandardCharsets.UTF_8);
        return all.isEmpty() ? 0 : 0;
    }
}

package com.arquitectura.bookshop.Infra.Adapters.Output.Blob;

import com.arquitectura.bookshop.Application.Ports.Output.BlobStoragePort;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.io.InputStream;

@Component
public class ClasspathBlobStorageAdapter implements BlobStoragePort {

    /**
     * Convención dev: container = "classpath", blobPath = ruta en resources.
     * Ej: container="classpath", blobPath="import/books.csv"
     */
    @Override
    public InputStream getBlob(String container, String blobPath) {
        if (!"classpath".equalsIgnoreCase(container)) {
            throw new IllegalArgumentException("Dev adapter only supports container=classpath");
        }
        try {
            return new ClassPathResource(blobPath).getInputStream();
        } catch (IOException e) {
            throw new RuntimeException("Classpath blob not found: " + blobPath, e);
        }
    }
}

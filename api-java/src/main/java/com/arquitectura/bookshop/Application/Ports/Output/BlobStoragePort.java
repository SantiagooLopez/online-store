package com.arquitectura.bookshop.Application.Ports.Output;

import java.io.InputStream;

public interface BlobStoragePort {
    InputStream getBlob(String container, String blobPath);
}
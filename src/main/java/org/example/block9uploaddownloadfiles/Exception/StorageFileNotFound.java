package org.example.block9uploaddownloadfiles.Exception;

public class StorageFileNotFound extends StorageException {

    public StorageFileNotFound(String message) {
        super(message);
    }

    public StorageFileNotFound(String message, Throwable cause) {
        super(message, cause);
    }
}

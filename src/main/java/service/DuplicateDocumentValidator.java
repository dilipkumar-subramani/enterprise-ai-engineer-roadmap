package service;

import java.nio.file.FileAlreadyExistsException;

public interface DuplicateDocumentValidator {
    void validate(String checksum) throws FileAlreadyExistsException;
}

package service;

import exception.DuplicateDocumentException;
import org.springframework.stereotype.Service;
import repository.DocumentRepository;

@Service
public class DuplicateDocumentValidatorImpl implements DuplicateDocumentValidator{

    private final DocumentRepository repository;

    public DuplicateDocumentValidatorImpl(DocumentRepository repository){
        this.repository = repository;
    }

    @Override
    public void validate(String checksum) throws DuplicateDocumentException {
         this.repository.findByCheckSum(checksum).ifPresent(
                document -> {
                    throw new DuplicateDocumentException("Document already exists: " + document.getDocumentName());
                }
        );
    }
}

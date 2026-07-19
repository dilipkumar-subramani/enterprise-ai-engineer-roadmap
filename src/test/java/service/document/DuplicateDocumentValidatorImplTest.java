package service.document;

import entity.Document;
import exception.DuplicateDocumentException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import repository.DocumentRepository;
import service.DuplicateDocumentValidatorImpl;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class DuplicateDocumentValidatorImplTest {

    @Mock
    public DocumentRepository repository;

    @InjectMocks
    private DuplicateDocumentValidatorImpl validator;
    private static final String CHECKSUM = "test";

    @Test
    void shouldNotThrowExceptionWhenDocumentDoesNotExist(){
        when(repository.findByCheckSum(CHECKSUM)).thenReturn(Optional.empty());
        validator.validate(CHECKSUM);
        verify(repository).findByCheckSum(CHECKSUM);
    }

    @Test
    void shouldThrowExceptionWhenDuplicateDocumentDoesExist() {
        Document document = createDocument();
        when(repository.findByCheckSum(CHECKSUM)).thenReturn(Optional.of(document));

        assertThrows(DuplicateDocumentException.class, () -> validator.validate(CHECKSUM));
    }

    @Test
    void shouldThrowRuntimeExceptionWhenDBDown(){
        when(repository.findByCheckSum(CHECKSUM))
                .thenThrow(new RuntimeException("DB Down"));

        assertThrows(RuntimeException.class,
                () -> validator.validate(CHECKSUM));
    }

    private Document createDocument() {
        Document document = new Document();
        document.setId(1L);
        document.setDocumentName("sample.pdf");
        document.setCheckSum(CHECKSUM);
        return document;
    }


}

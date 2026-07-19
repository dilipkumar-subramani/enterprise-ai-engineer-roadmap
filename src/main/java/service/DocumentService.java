package service;

import dto.request.DocumentUploadRequest;
import dto.response.DocumentUploadResponse;
import entity.Document;

import mapper.DocumentMapper;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import repository.DocumentRepository;
import service.checksum.ChecksumService;

@Service
public class DocumentService {

    private  final DocumentRepository repository;
    private  final ChecksumService checksumService;
    private final DuplicateDocumentValidator duplicateDocumentValidator;
    private  final DocumentMapper mapper;
    private final KafkaProducer kafkaProducer;

    public DocumentService(DocumentRepository repository, ChecksumService checksumService, DuplicateDocumentValidator duplicateDocumentValidator, DocumentMapper mapper, KafkaProducer kafkaProducer){
        this.repository = repository;
        this.checksumService = checksumService;
        this.duplicateDocumentValidator = duplicateDocumentValidator;
        this.mapper = mapper;
        this.kafkaProducer = kafkaProducer;
    }

    public DocumentUploadResponse upload(DocumentUploadRequest request, MultipartFile file){

        // Step 1
        validateRequest(request);

        // Step 2
        validateFile(file);

        // Step 3
        String checksum = generateChecksum(file);

        // Step 4
        checkDuplicate(checksum);

        // Step 5
        Document document = mapToEntity(request, checksum);

        // Step 6
        repository.save(document);

        // Step 7
        return mapToResponse(document);
    }

    private void checkDuplicate(String checksum) {
    }

    private String generateChecksum(MultipartFile file) {
        return "";
    }

    private Document mapToEntity(DocumentUploadRequest request, String checksum) {
        return new Document();
    }

    private DocumentUploadResponse mapToResponse(Document document) {
        return  new DocumentUploadResponse();
    }

    private void validateFile(MultipartFile file) {
    }

    private void validateRequest(DocumentUploadRequest request) {
    }
}

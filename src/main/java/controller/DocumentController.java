package controller;

import dto.request.DocumentUploadRequest;
import dto.response.DocumentUploadResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import service.DocumentService;

@RestController
@RequestMapping("/api/v1/documents")
public class DocumentController {
    private  final DocumentService documentService;

    public DocumentController(DocumentService documentService){
        this.documentService = documentService;
    }

    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<DocumentUploadResponse> upload(@RequestPart("metadata") DocumentUploadRequest request, @RequestPart("file")MultipartFile file){
        var response = this.documentService.upload(request, file);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(response);
    }
}

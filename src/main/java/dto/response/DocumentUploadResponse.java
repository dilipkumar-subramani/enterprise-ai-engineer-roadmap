package dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DocumentUploadResponse {
    private Long documentId;
    private String documentName;
    private String status;
    private String message;
    private String version;
}

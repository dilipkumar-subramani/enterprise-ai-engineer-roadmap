package dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DocumentUploadRequest {
    private String documentName;

    private String department;

    private String description;

    private String file;

    private String filePath;


}

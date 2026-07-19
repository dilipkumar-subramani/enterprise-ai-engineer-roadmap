package entity;

import dto.DocumentStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "documents",
uniqueConstraints = {
        @UniqueConstraint(
        name = "uk_checksum",
        columnNames =  {"checksum"}
        )
})
@Getter
@Setter
public class Document {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private  String documentName;
    private  String department;
    private int version;
    private  String storagePath;
    private  String checkSum;
    @Enumerated(EnumType.STRING)
    private DocumentStatus status;
    private  boolean isActive;
    private  String createdBy;
    private  String updatedBy;
    private String createdDate;
    private String updatedDate;
}

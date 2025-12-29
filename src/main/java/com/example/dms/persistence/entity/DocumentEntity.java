package com.example.dms.persistence.entity;

import com.example.dms.persistence.enums.DocumentStatus;
import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "documents")
public class DocumentEntity extends BaseEntity {

    @Id
    @Column(name = "id", nullable = false, updatable = false)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "user_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_documents_user")
    )
    private UserEntity user;

    @Column(name = "file_name", nullable = false, length = 255)
    private String fileName;

    @Column(name = "content_type", nullable = false, length = 100)
    private String contentType;

    @Column(name = "file_size", nullable = false)
    private long fileSize;

    @Column(name = "s3_key", nullable = false, length = 500)
    private String s3Key;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 50)
    private DocumentStatus status;

    protected DocumentEntity() {
    }

    public DocumentEntity(
            UUID id,
            UserEntity user,
            String fileName,
            String contentType,
            long fileSize,
            String s3Key,
            DocumentStatus status
    ) {
        this.id = id;
        this.user = user;
        this.fileName = fileName;
        this.contentType = contentType;
        this.fileSize = fileSize;
        this.s3Key = s3Key;
        this.status = status;
        onCreate();
    }

    @PreUpdate
    protected void preUpdate() {
        onUpdate();
    }

    public UUID getId() {
        return id;
    }
}

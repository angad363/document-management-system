package com.example.dms.service;

import com.example.dms.persistence.entity.DocumentEntity;
import com.example.dms.persistence.entity.UserEntity;
import com.example.dms.persistence.enums.DocumentStatus;
import com.example.dms.persistence.repository.DocumentRepository;
import com.example.dms.persistence.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class DocumentService {

    private final DocumentRepository documentRepository;
    private final UserRepository userRepository;

    public DocumentService(
            DocumentRepository documentRepository,
            UserRepository userRepository
    ) {
        this.documentRepository = documentRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public DocumentEntity createDocument(
            UUID userId,
            String fileName,
            String contentType,
            long fileSize,
            String s3Key
    ) {
        UserEntity user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        DocumentEntity document = new DocumentEntity(
                UUID.randomUUID(),
                user,
                fileName,
                contentType,
                fileSize,
                s3Key,
                DocumentStatus.UPLOADING
        );

        return documentRepository.save(document);
    }

    @Transactional(readOnly = true)
    public List<DocumentEntity> listDocuments(UUID userId) {
        return documentRepository.findByUserId(userId);
    }
}

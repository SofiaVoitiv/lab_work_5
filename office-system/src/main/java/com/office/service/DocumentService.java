package com.office.service;

import com.office.model.Document;
import com.office.repository.DocumentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class DocumentService {

    private final DocumentRepository repo;

    public List<Document> getAll() {
        return repo.findAll();
    }

    public Document getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Document not found: " + id));
    }

    public Document create(Document doc) {
        Document saved = repo.save(doc);
        log.info("Created document id={} type={} title='{}'", saved.getId(), saved.getType(), saved.getTitle());
        return saved;
    }

    public Document update(Long id, Document incoming) {
        Document existing = getById(id);
        existing.setTitle(incoming.getTitle());
        existing.setAuthor(incoming.getAuthor());
        existing.setPages(incoming.getPages());
        existing.setAmount(incoming.getAmount());
        Document saved = repo.save(existing);
        log.info("Updated document id={}", id);
        return saved;
    }

    public void delete(Long id) {
        repo.deleteById(id);
        log.info("Deleted document id={}", id);
    }
}

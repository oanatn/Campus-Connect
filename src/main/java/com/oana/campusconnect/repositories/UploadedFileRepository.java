package com.oana.campusconnect.repositories;

import com.oana.campusconnect.models.UploadedFile;

import java.util.List;
import java.util.Optional;

public interface UploadedFileRepository {
    public UploadedFile save(UploadedFile file);
    public Optional<UploadedFile> findById(long id);
    public List<UploadedFile> findByPost(long postId);
    public void delete(long id);
}

package com.oana.campusconnect.services;

import com.oana.campusconnect.models.UploadedFile;
import com.oana.campusconnect.repositories.UploadedFileRepository;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Service
public class UploadedFileService {

    private static final Path UPLOAD_DIR = Paths.get("uploads");

    private static final ExecutorService executor =Executors.newFixedThreadPool(2);

    private final UploadedFileRepository files;
    private final PostService posts;

    public UploadedFileService(UploadedFileRepository files, PostService posts) {
        this.files = files;
        this.posts = posts;
    }

    public UploadedFile uploadFile(long uploaderId, long postId, MultipartFile multipart) throws IOException {
        posts.findById(postId)
                .orElseThrow(() -> new RuntimeException("Post not found"));
        if (!Files.exists(UPLOAD_DIR)) {
            Files.createDirectories(UPLOAD_DIR);
        }
        String originalName = multipart.getOriginalFilename();
        if (originalName == null || originalName.isBlank()) {
            throw new IllegalArgumentException("File must have a name");
        }
        String storedName = System.currentTimeMillis() + "_" + originalName;
        Path path = UPLOAD_DIR.resolve(storedName);
        executor.submit(() -> {
            try {
                Files.copy(multipart.getInputStream(), path,
                        StandardCopyOption.REPLACE_EXISTING);
                System.out.println("File saved in background thread: " +
                        Thread.currentThread().getName());
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
        UploadedFile f = new UploadedFile(0, uploaderId, postId, path.toString(), originalName, LocalDateTime.now());
        return files.save(f);
    }

    public List<UploadedFile> getFilesForPost(long postId) {
        return files.findByPost(postId);
    }

    public UploadedFile getMetadata(long id) {
        return files.findById(id)
                .orElseThrow(() -> new RuntimeException("File not found"));
    }

    public Resource loadFile(long id) {
        UploadedFile f = getMetadata(id);
        return new FileSystemResource(f.getFilePath());
    }
}

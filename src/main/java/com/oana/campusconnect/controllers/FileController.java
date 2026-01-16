package com.oana.campusconnect.controllers;

import com.oana.campusconnect.models.UploadedFile;
import com.oana.campusconnect.security.SecurityUser;
import com.oana.campusconnect.services.UploadedFileService;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/files")
public class FileController {

    private final UploadedFileService files;

    public FileController(UploadedFileService files) {
        this.files = files;
    }

    @PostMapping("/upload")
    public UploadedFile upload(@RequestParam("postId") long postId,
                               @RequestParam("file") MultipartFile file,
                               @AuthenticationPrincipal SecurityUser principal) throws Exception {

        long userId = principal.getDomainUser().getID();

        return files.uploadFile(userId, postId, file);
    }

    @GetMapping("/{id}/download")
    public ResponseEntity<Resource> download(@PathVariable long id) {

        UploadedFile meta = files.getMetadata(id);
        Resource resource = files.loadFile(id);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + meta.getFilename() + "\"")
                .body(resource);
    }

    @GetMapping("/post/{postId}")
    public UploadedFile byPost(@PathVariable long postId) {
        List<UploadedFile> list = files.getFilesForPost(postId);
        if (list.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        return list.get(0); // or return the full list if you allow multiple
    }
}

package com.oana.campusconnect.models;

import java.time.LocalDateTime;

public class UploadedFile {
    private long ID;
    private long uploaderID;
    private long postID;
    private String filePath;
    private String filename;
    private LocalDateTime uploadedAt;

    public String getFilename() {
        return filename;
    }

    public void setFilename(String filename) {
        this.filename = filename;
    }


    public long getID() {
        return ID;
    }

    public void setID(long ID) {
        this.ID = ID;
    }

    public long getUploaderID() {
        return uploaderID;
    }

    public void setUploaderID(long uploaderID) {
        this.uploaderID = uploaderID;
    }

    public long getPostID() {
        return postID;
    }

    public void setPostID(long postID) {
        this.postID = postID;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public LocalDateTime getUploadedAt() {
        return uploadedAt;
    }

    public void setUploadedAt(LocalDateTime uploadedAt) {
        this.uploadedAt = uploadedAt;
    }

    public UploadedFile(long id, long userId, long postId, String filePath, String name, LocalDateTime uploaded) {
    this.ID=id;
    this.uploaderID=userId;
    this.postID=postId;
    this.filePath=filePath;
    this.filename=name;
    this.uploadedAt=uploaded;
}


}



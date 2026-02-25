package com.sakura.manager;

public class Member {
    private String name;
    private String fileKey;
    private String imageUrl; // S3のURLを入れる予定

    public Member(String name, String fileKey, String imageUrl) {
        this.name = name;
        this.fileKey = fileKey;
        this.imageUrl = imageUrl;
    }

    // Getter（これがないと画面に表示されません）
    public String getName() { return name; }
    public String getFileKey() { return fileKey; }
    public String getImageUrl() { return imageUrl; }
}
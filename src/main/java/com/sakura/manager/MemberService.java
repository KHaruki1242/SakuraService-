package com.sakura.manager;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Service;

import software.amazon.awssdk.regions.Region; // ←これがRegionの正体
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.ListObjectsV2Request;

@Service
public class MemberService {

    public List<Member> getAllMembers() {
        List<Member> memberList = new ArrayList<>();
        String bucketName = {AWSNAME};
        String dbUrl = {dburl};

        try (S3Client s3 = S3Client.builder().region(Region.AP_NORTHEAST_1).build();
             Connection conn = DriverManager.getConnection(dbUrl, user, pass)) {

            // 1. S3からキーを取得
            Set<String> s3Keys = new HashSet<>();
            s3.listObjectsV2(ListObjectsV2Request.builder().bucket(bucketName).build())
              .contents().forEach(obj -> {
                  String fileName = obj.key().substring(obj.key().lastIndexOf("/") + 1);
                  if (fileName.contains(".")) {
                      s3Keys.add(fileName.substring(0, fileName.lastIndexOf(".")).toLowerCase());
                  }
              });

            // 2. DBからデータを取得して、S3に存在する人だけリストに追加
            String sql = "SELECT file_key, name FROM members";
            ResultSet rs = conn.createStatement().executeQuery(sql);
            while (rs.next()) {
                String key = rs.getString("file_key");
                String name = rs.getString("name");
                
                if (s3Keys.contains(key.toLowerCase())) {
                    // S3の公開URLを生成（後でブラウザに表示するため）
                    // ※S3のパス構造に合わせて調整してください
                    String imageUrl = "S3の画像ファイルのあるURL";
                    memberList.add(new Member(name, key, imageUrl));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return memberList;
    }
}
package utils;

import software.amazon.awssdk.auth.credentials.*;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * Utility class for uploading files to an AWS S3 bucket.
 */
public class S3Uploader {

    private static final String BUCKET_NAME = "esptestingbuckets"; // Replace with your bucket name
    private static final Region REGION = Region.AP_SOUTH_1;
    private static final String PROFILE_NAME = "stepmint-profile";

    private static final String S3_BASE_URL = "https://" + BUCKET_NAME + ".s3." + REGION + ".amazonaws.com/";
    private static final S3Client s3 = buildS3Client();

    /**
     * Uploads a local file to the specified S3 key.
     */
    public static void uploadToS3(String localFilePath, String s3Key) throws IOException {
        File file = new File(localFilePath);
        if (!file.exists()) throw new IOException("File not found: " + localFilePath);

        String contentType = detectContentType(localFilePath);

        PutObjectRequest request = PutObjectRequest.builder()
                .bucket(BUCKET_NAME)
                .key(s3Key)
                .contentType(contentType)
                .build();

        s3.putObject(request, RequestBody.fromFile(file));
        System.out.println("✅ Uploaded to S3: " + s3Key);
        System.out.println("📎 S3 URL: " + getS3Url(s3Key));
    }

    /**
     * Recursively uploads all files from a given base directory to S3 while preserving folder structure.
     */
    public static void uploadDirectory(String baseDirPath) throws IOException {
        Path basePath = Paths.get(baseDirPath).toAbsolutePath();
        uploadDirectoryRecursive(basePath.toFile(), basePath);
    }

    private static void uploadDirectoryRecursive(File currentFile, Path basePath) throws IOException {
        if (currentFile.isFile()) {
            String relativePath = basePath.relativize(currentFile.toPath()).toString().replace("\\", "/");
            String s3Key = "reports/" + relativePath;
            uploadToS3(currentFile.getAbsolutePath(), s3Key);
        } else if (currentFile.isDirectory()) {
            for (File file : currentFile.listFiles()) {
                uploadDirectoryRecursive(file, basePath);
            }
        }
    }

    public static String getS3Url(String s3Key) {
        return S3_BASE_URL + s3Key;
    }

    private static String detectContentType(String filePath) {
        if (filePath.endsWith(".html")) return "text/html";
        if (filePath.endsWith(".mp4")) return "video/mp4";
        if (filePath.endsWith(".png")) return "image/png";
        if (filePath.endsWith(".jpg") || filePath.endsWith(".jpeg")) return "image/jpeg";
        return "application/octet-stream";
    }

    private static S3Client buildS3Client() {
        try {
            return S3Client.builder()
                    .region(REGION)
                    .credentialsProvider(ProfileCredentialsProvider.create(PROFILE_NAME))
                    .build();
        } catch (Exception e) {
            System.err.println("⚠️ Failed to load '" + PROFILE_NAME + "', falling back to environment credentials.");
            return S3Client.builder()
                    .region(REGION)
                    .credentialsProvider(EnvironmentVariableCredentialsProvider.create())
                    .build();
        }
    }
}

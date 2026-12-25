package myjava.university_management_system.service;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class PhotoStorageService {

    private static final Path UPLOAD_ROOT = Paths.get("uploads").toAbsolutePath().normalize();
    private static final long MAX_SIZE_BYTES = 2L * 1024 * 1024; // 2 MB
    private static final Set<String> ALLOWED_EXTENSIONS = Set.of("jpg", "jpeg", "png", "webp");

    public String savePhoto(MultipartFile file, String folder) {
        if (file == null || file.isEmpty()) {
            return null;
        }
        if (file.getSize() > MAX_SIZE_BYTES) {
            throw new IllegalArgumentException("Photo must be 2 MB or smaller.");
        }

        String contentType = file.getContentType();
        if (contentType == null || !contentType.toLowerCase(Locale.ROOT).startsWith("image/")) {
            throw new IllegalArgumentException("Only image files (JPG, PNG, WEBP) are allowed.");
        }

        String originalName = file.getOriginalFilename();
        String ext = extractExtension(originalName);
        if (!ALLOWED_EXTENSIONS.contains(ext)) {
            throw new IllegalArgumentException("Only JPG, PNG, or WEBP photos are allowed.");
        }

        Path targetDir = UPLOAD_ROOT.resolve("photos").resolve(folder).normalize();
        if (!targetDir.startsWith(UPLOAD_ROOT)) {
            throw new IllegalArgumentException("Invalid upload folder.");
        }

        String filename = UUID.randomUUID() + "." + ext;
        Path targetFile = targetDir.resolve(filename).normalize();

        try {
            Files.createDirectories(targetDir);
            try (InputStream in = file.getInputStream()) {
                Files.copy(in, targetFile, StandardCopyOption.REPLACE_EXISTING);
            }
        } catch (IOException ex) {
            throw new IllegalStateException("Failed to save uploaded photo.", ex);
        }

        return "/uploads/photos/" + folder + "/" + filename;
    }

    public void deletePhotoIfExists(String webPath) {
        if (webPath == null || !webPath.startsWith("/uploads/")) {
            return;
        }
        String relative = webPath.substring("/uploads/".length());
        Path targetFile = UPLOAD_ROOT.resolve(relative).normalize();
        if (!targetFile.startsWith(UPLOAD_ROOT)) {
            return;
        }
        try {
            Files.deleteIfExists(targetFile);
        } catch (IOException ignored) {
        }
    }

    private String extractExtension(String filename) {
        if (filename == null) {
            return "";
        }
        int dot = filename.lastIndexOf('.');
        if (dot < 0 || dot == filename.length() - 1) {
            return "";
        }
        return filename.substring(dot + 1).toLowerCase(Locale.ROOT);
    }
}

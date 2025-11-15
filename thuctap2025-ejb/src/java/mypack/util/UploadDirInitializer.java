// src/main/java/mypack/util/UploadDirInitializer.java
package mypack.util;

import jakarta.annotation.PostConstruct;
import jakarta.ejb.Singleton;
import jakarta.ejb.Startup;
import java.nio.file.Files;
import java.nio.file.Paths;

@Singleton
@Startup
public class UploadDirInitializer {
    // DÙNG THƯ MỤC TRONG DOMAIN → AN TOÀN 100%
    public static final String UPLOAD_DIR = 
        System.getProperty("com.sun.aas.instanceRoot") + "/docroot/uploads/materials/";

    @PostConstruct
    public void init() {
        try {
            java.nio.file.Path path = Paths.get(UPLOAD_DIR);
            Files.createDirectories(path);
            System.out.println("[OK] Thư mục upload đã sẵn sàng: " + UPLOAD_DIR);
        } catch (Exception e) {
            System.err.println("[ERROR] Không tạo được thư mục: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
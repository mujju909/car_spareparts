
package com.example.car.controller;

import org.springframework.web.bind.annotation.*;
        import org.springframework.web.multipart.MultipartFile;

import java.io.File;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
public class UploadController {

    @PostMapping("/upload")
    public String uploadImage(@RequestParam("file") MultipartFile file) {
        try {
            String uploadDir = System.getProperty("user.dir") + "/uploads/";

            File dir = new File(uploadDir);
            if (!dir.exists()) {
                dir.mkdirs();
            }

            String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();

            File destination = new File(uploadDir + fileName);
            file.transferTo(destination);

            return "http://localhost:5000/uploads/" + fileName;

        } catch (Exception e) {
            e.printStackTrace();
            return "Error uploading file";
        }
    }
}
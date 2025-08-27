package org.example.block9uploaddownloadfiles.Controller;

import jakarta.servlet.ServletRequest;
import org.apache.commons.io.FilenameUtils;
import org.example.block9uploaddownloadfiles.Dto.Input.CreateFileDto;
import org.example.block9uploaddownloadfiles.Dto.Output.FileDto;
import org.example.block9uploaddownloadfiles.Entity.File;
import org.example.block9uploaddownloadfiles.Mapper.FileMapper;
import org.example.block9uploaddownloadfiles.Service.FileService;
import org.example.block9uploaddownloadfiles.Service.FileServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Optional;

@RestController
@RequestMapping("/files")
public class FileController {

    @Autowired
    private FileServiceImpl fileServiceImpl;
    @Autowired
    private FileMapper fileMapper;

    // CHECKED. It works correctly
    @PostMapping(
            path = "/upload",
            consumes = {MediaType.MULTIPART_FORM_DATA_VALUE}
    )
    public ResponseEntity<File> saveFile(
            @RequestParam("file") MultipartFile createFile,
            @RequestParam("category")  String category,
            @RequestParam("type") String type) throws IOException {

        CreateFileDto createFileDto1 = CreateFileDto.builder().build();
        createFileDto1.setCategory(category);
        createFileDto1.setFile(createFile);

        System.out.println("llega al controlador");
        File file = fileServiceImpl.save(createFileDto1, type);
        return ResponseEntity.ok(file);
    }


    @GetMapping("/{id}")
    public ResponseEntity<byte[]> getFileById(@PathVariable int id) throws IOException {
        Optional<File> fileOptional = fileServiceImpl.getFileById(id);
        if(fileOptional.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        File file = fileOptional.get();
        Path filePath = fileServiceImpl.getFilePath(file.getFilename());
        byte[] fileContent = Files.readAllBytes(filePath);

        String mimeType = Files.probeContentType(filePath);
        if(mimeType == null) {
            mimeType = "application/octet-stream";
        }

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + file.getFilename() + "\"")
                .contentType(MediaType.parseMediaType(mimeType))
                .body(fileContent);
    }


    @GetMapping("/name/{name}")
    public ResponseEntity<FileSystemResource> getFileByName(@PathVariable String name) {
        Optional<File> file = fileServiceImpl.getFileByName(name);
        Path filePath = fileServiceImpl.getFilePath(file.get().getFilename());

        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(new FileSystemResource(filePath));
    }

    // CHECKED. It works correctly
    @PutMapping("/path")
    public ResponseEntity<Void> setDirectory(@RequestParam("directory") String directory) throws IOException {
        fileServiceImpl.setDirectory(directory);

        return ResponseEntity.ok().build();
    }

    @GetMapping("/getPath")
    public ResponseEntity<Path> getDirectory() {
        Path path = fileServiceImpl.getDirectory();
        return ResponseEntity.ok(path);
    }
}

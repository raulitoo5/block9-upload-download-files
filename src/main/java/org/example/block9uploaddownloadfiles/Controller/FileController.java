package org.example.block9uploaddownloadfiles.Controller;

import jakarta.servlet.ServletRequest;
import org.apache.commons.io.FilenameUtils;
import org.apache.coyote.BadRequestException;
import org.example.block9uploaddownloadfiles.Configuration.StorageProperties;
import org.example.block9uploaddownloadfiles.Dto.Input.CreateFileDto;
import org.example.block9uploaddownloadfiles.Dto.Output.FileDto;
import org.example.block9uploaddownloadfiles.Entity.File;
import org.example.block9uploaddownloadfiles.Mapper.FileMapper;
import org.example.block9uploaddownloadfiles.Service.FileService;
import org.example.block9uploaddownloadfiles.Service.FileServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.core.io.FileSystemResource;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Optional;

@RestController
@RequestMapping("/files")
public class FileController {

    @Autowired
    private FileServiceImpl fileServiceImpl;
    @Autowired
    private FileMapper fileMapper;
    @Autowired
    private StorageProperties storageProperties;

    // CHECKED. It works correctly
    @PostMapping(
            path = "/upload",
            consumes = {MediaType.MULTIPART_FORM_DATA_VALUE}
    )
    public ResponseEntity<FileDto> saveFile(
            @RequestParam("file") MultipartFile createFile,
            @RequestParam("category")  String category,
            @RequestParam("type") String type) throws IOException {

        // Aquí tengo una duda, en el controaldor se puede hacer esto?? O directamente le paso al servicio
        // por parametro todas las cosas
        CreateFileDto createFileDto1 = CreateFileDto.builder().build();
        createFileDto1.setCategory(category);
        createFileDto1.setFile(createFile);

        FileDto fileDto = fileServiceImpl.save(createFileDto1, type);
        return ResponseEntity.ok(fileDto);
    }

    // CHECKED. It works correctly
    @GetMapping("/{id}")
    public ResponseEntity<FileDto> getFileById(@PathVariable int id) throws IOException {
        Optional<FileDto> fileDto = fileServiceImpl.getFileById(id);
        return ResponseEntity.ok(fileDto.get());
    }

    //CHECKED. It works correctly
    @GetMapping("/name/{name}")
    public ResponseEntity<FileDto> getFileByName(@PathVariable String name) throws BadRequestException {
        Optional<FileDto> fileDto = fileServiceImpl.getFileByName(name);
        return ResponseEntity.ok(fileDto.get());
    }

    // CHECKED. It works correctly
    @PutMapping("/path")
    public ResponseEntity<Void> setDirectory(@RequestParam("directory") String directory) throws IOException {
        fileServiceImpl.setDirectory(directory);

        return ResponseEntity.ok().build();
    }
}

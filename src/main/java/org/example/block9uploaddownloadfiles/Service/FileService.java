package org.example.block9uploaddownloadfiles.Service;

import org.example.block9uploaddownloadfiles.Dto.Input.CreateFileDto;
import org.example.block9uploaddownloadfiles.Dto.Input.UpdateFileDto;
import org.example.block9uploaddownloadfiles.Dto.Output.FileDto;
import org.example.block9uploaddownloadfiles.Entity.File;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Optional;

public interface FileService {
    File save(CreateFileDto createFileDto, String type) throws IOException;
    File modifyFile(UpdateFileDto updateFileDto);
    Optional<File> getFileById(int id);
    Optional<File> getFileByName(String name);
    Path getFilePath (String filename);
    void setDirectory(String directory) throws IOException;
    Path getDirectory();
}

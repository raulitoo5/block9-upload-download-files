package org.example.block9uploaddownloadfiles.Service;

import org.apache.coyote.BadRequestException;
import org.example.block9uploaddownloadfiles.Dto.Input.CreateFileDto;
import org.example.block9uploaddownloadfiles.Dto.Input.UpdateFileDto;
import org.example.block9uploaddownloadfiles.Entity.File;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Optional;

public interface FileService {
    File save(CreateFileDto createFileDto, String type) throws IOException;
    Optional<File> getFileById(int id) throws BadRequestException;
    Optional<File> getFileByName(String name) throws BadRequestException;
    void setDirectory(String directory) throws IOException;
}

package org.example.block9uploaddownloadfiles.Service;

import org.apache.coyote.BadRequestException;
import org.example.block9uploaddownloadfiles.Dto.Input.CreateFileDto;
import org.example.block9uploaddownloadfiles.Dto.Input.UpdateFileDto;
import org.example.block9uploaddownloadfiles.Dto.Output.FileDto;
import org.example.block9uploaddownloadfiles.Entity.File;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Optional;

public interface FileService {
    FileDto save(CreateFileDto createFileDto, String type) throws IOException;
    Optional<FileDto> getFileById(int id) throws BadRequestException;
    Optional<FileDto> getFileByName(String name) throws BadRequestException;
    void setDirectory(String directory) throws IOException;
}

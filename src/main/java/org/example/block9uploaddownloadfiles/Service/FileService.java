package org.example.block9uploaddownloadfiles.Service;

import org.example.block9uploaddownloadfiles.Dto.Input.UpdateFileDto;
import org.example.block9uploaddownloadfiles.Dto.Output.FileDto;
import org.example.block9uploaddownloadfiles.Entity.File;

public interface FileService {
    Boolean save(File file);
    File modifyFile(UpdateFileDto updateFileDto);
    FileDto getFileById(int id);
    FileDto getFileByName(String name);
}

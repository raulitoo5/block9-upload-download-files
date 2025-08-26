package org.example.block9uploaddownloadfiles.Service;

import org.example.block9uploaddownloadfiles.Dto.Input.UpdateFileDto;
import org.example.block9uploaddownloadfiles.Dto.Output.FileDto;
import org.example.block9uploaddownloadfiles.Entity.File;
import org.springframework.stereotype.Service;

@Service
public class FileServiceImpl implements FileService {
    @Override
    public Boolean save(File file) {
        return null;
    }

    @Override
    public File modifyFile(UpdateFileDto updateFileDto) {
        return null;
    }

    @Override
    public FileDto getFileById(int id) {
        return null;
    }

    @Override
    public FileDto getFileByName(String name) {
        return null;
    }
}

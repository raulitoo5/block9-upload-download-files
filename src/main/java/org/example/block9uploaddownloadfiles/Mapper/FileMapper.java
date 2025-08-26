package org.example.block9uploaddownloadfiles.Mapper;

import org.example.block9uploaddownloadfiles.Dto.Input.CreateFileDto;
import org.example.block9uploaddownloadfiles.Dto.Input.UpdateFileDto;
import org.example.block9uploaddownloadfiles.Dto.Output.FileDto;
import org.example.block9uploaddownloadfiles.Entity.File;
import org.mapstruct.Mapper;

@Mapper(componentModel="spring")
public interface FileMapper {
    File toEntity(CreateFileDto createFileDto);
    File toEntity(UpdateFileDto updateFileDto);
    File toEntity(FileDto fileDto);

    CreateFileDto toCreateFileDto(File file);
    UpdateFileDto toUpdateFileDto(File file);
    FileDto toFileDto(File file);
}

package org.example.block9uploaddownloadfiles.Service;

import org.apache.commons.io.FilenameUtils;
import org.apache.coyote.BadRequestException;
import org.example.block9uploaddownloadfiles.Configuration.StorageProperties;
import org.example.block9uploaddownloadfiles.Dto.Input.CreateFileDto;
import org.example.block9uploaddownloadfiles.Dto.Output.FileDto;
import org.example.block9uploaddownloadfiles.Entity.File;
import org.example.block9uploaddownloadfiles.Mapper.FileMapper;
import org.example.block9uploaddownloadfiles.Repository.FileRepository;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Date;
import java.util.Optional;

@Service
public class FileServiceImpl implements FileService {

    private FileRepository fileRepository;
    private StorageProperties storageProperties;
    private Path filePath;
    private final FileMapper fileMapper;

    public FileServiceImpl(FileRepository fileRepository, StorageProperties storageProperties,
                           FileMapper fileMapper) {
        this.fileRepository = fileRepository;
        this.storageProperties = storageProperties;
        // Paths.get builds a Path object (system route) from the string given as argument
        this.filePath = Paths.get(storageProperties.getLocation());

        try {
            // Files is a utilitary class from java.nio.file with static methods to IO (create directories, copy etc)
            Files.createDirectories(this.filePath);
            // IOException is lanzado when there are problems of IO (permissions, full disk, invalid path, etc)
        } catch (IOException e){
            throw new RuntimeException ("Error al crear el directorio de la fichero");
        }
        this.fileMapper = fileMapper;
    }

    @Override
    public FileDto save(CreateFileDto createFileDto, String type) throws IOException {
        String extension = FilenameUtils.getExtension(createFileDto.getFile().getOriginalFilename());
        if(!extension.equalsIgnoreCase(type)){
            return null;
        }

        String fileName = StringUtils.cleanPath(createFileDto.getFile().getOriginalFilename());
        Path destination = filePath.resolve(fileName);
        Files.copy(createFileDto.getFile().getInputStream(), destination, StandardCopyOption.REPLACE_EXISTING);

        File file = File.builder().build();
        file.setCategory(createFileDto.getCategory());
        file.setUploadDate(new Date());
        file.setFilename(fileName);

        fileRepository.save(file);
        FileDto fileDto = fileMapper.toFileDto(file);
        return fileDto;
    }

    @Override
    public Optional<FileDto> getFileById(int id) throws BadRequestException{
        Optional<File> file = fileRepository.findById(id);

        // Directory where the retrieved file will be copied
        String DownloadPath = "C:\\Users\\EM2025008013\\Downloads";

        // Path including the file name
        DownloadPath = DownloadPath + "/" + file.get().getFilename();

        // Path where the retrieved file is stored in the system
        String downFile = storageProperties.getLocation() + "/" + file.get().getFilename();
        try{
            Files.copy(Path.of(downFile), Path.of(DownloadPath), StandardCopyOption.REPLACE_EXISTING);
        } catch (Exception e) {
            throw new BadRequestException(e.getMessage());
        }

        FileDto fileDto = fileMapper.toFileDto(file.get());
        return Optional.of(fileDto);
    }

    @Override
    public Optional<FileDto> getFileByName(String name) throws BadRequestException{

        Optional<File> file = fileRepository.findFirstByFilename(name);
        String DownloadPath = "C:\\Users\\EM2025008013\\Downloads";
        DownloadPath = DownloadPath + "/" + file.get().getFilename();

        String downFile = storageProperties.getLocation() + "/" + file.get().getFilename();
        try{
            Files.copy(Path.of(downFile), Path.of(DownloadPath), StandardCopyOption.REPLACE_EXISTING);
        } catch (Exception e) {
            throw new BadRequestException(e.getMessage());
        }
        FileDto fileDto = fileMapper.toFileDto(file.get());
        return Optional.of(fileDto);
    }

    public void setDirectory(String directory) throws IOException {
        // We have to make sure that we create the directory if it doesn´t exist.
        // This converts the string given to a Path
        // toAbsolutePath() transform the path to an absolute path
        // normalize() cleans the path eliminating errors like (.) or /

        Path newPath = Paths.get(directory).toAbsolutePath().normalize();

        // Creates the directory if it doesn´t exist.
        Files.createDirectories(newPath);
        this.filePath = newPath;
    }
}

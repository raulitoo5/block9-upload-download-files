package org.example.block9uploaddownloadfiles.Service;

import org.apache.commons.io.FilenameUtils;
import org.example.block9uploaddownloadfiles.Configuration.StorageProperties;
import org.example.block9uploaddownloadfiles.Dto.Input.CreateFileDto;
import org.example.block9uploaddownloadfiles.Dto.Input.UpdateFileDto;
import org.example.block9uploaddownloadfiles.Dto.Output.FileDto;
import org.example.block9uploaddownloadfiles.Entity.File;
import org.example.block9uploaddownloadfiles.Repository.FileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Date;
import java.util.Optional;

@Service
public class FileServiceImpl implements FileService {

    @Autowired
    private FileRepository fileRepository;

    // EXPLICAR PORQUE PONGO ESTO
    private Path filePath;

    public FileServiceImpl(FileRepository fileRepository, StorageProperties storageProperties) {
        this.fileRepository = fileRepository;

        // EXPLICAR ESTA FUNCIÓN
        this.filePath = Paths.get(storageProperties.getLocation());

        try {
            // EXPLICAR DE DONDE SALE FILES
            Files.createDirectories(this.filePath);

            // explicar IOEXCEPTION
        } catch (IOException e){
            throw new RuntimeException ("Error al crear el directorio de la fichero");
        }
    }

    @Override
    public File save(CreateFileDto createFileDto, String type) throws IOException {
        System.out.println("llega al servicio");
        String extension = FilenameUtils.getExtension(createFileDto.getFile().getOriginalFilename());
        if(!extension.equalsIgnoreCase(type)){
            return null;
        }

        // Que hace esto
        String fileName = StringUtils.cleanPath(createFileDto.getFile().getOriginalFilename());
        Path destination = filePath.resolve(fileName);
        Files.copy(createFileDto.getFile().getInputStream(), destination, StandardCopyOption.REPLACE_EXISTING);

        File file = File.builder().build();
        file.setCategory(createFileDto.getCategory());
        file.setUploadDate(new Date());
        file.setFilename(fileName);

        return fileRepository.save(file);
    }

    @Override
    public File modifyFile(UpdateFileDto updateFileDto) {
        return null;
    }

    @Override
    public Optional<File> getFileById(int id) {
        return fileRepository.findById(id);
    }

    @Override
    public Optional<File> getFileByName(String name) {
        return fileRepository.findByFilename(name);
    }

    // pARA QUE SIRVE ESTE METODO Y QUE HACE RESOLVE
    @Override
    public Path getFilePath(String filename) {
        return filePath.resolve(filename);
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

    @Override
    public Path getDirectory() {
        return filePath;
    }
}

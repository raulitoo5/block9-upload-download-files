package org.example.block9uploaddownloadfiles.Repository;

import org.example.block9uploaddownloadfiles.Entity.File;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface FileRepository extends JpaRepository<File,Integer> {
    Optional<File> findFirstByFilename(String filename);
}

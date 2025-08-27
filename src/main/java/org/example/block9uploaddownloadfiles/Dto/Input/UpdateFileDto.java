package org.example.block9uploaddownloadfiles.Dto.Input;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

// This DTO is never used because the PUT operations of this exercise
// don’t change the file. It changes the path where the files
// are going to be stored when we use POST endpoints

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateFileDto {
    private Integer id;
    private String filename;
    private String category;
}

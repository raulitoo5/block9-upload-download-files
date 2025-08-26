package org.example.block9uploaddownloadfiles.Dto.Input;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateFileDto {
    private Integer id;
    private String filename;
    private String category;
}

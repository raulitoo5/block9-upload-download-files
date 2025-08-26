package org.example.block9uploaddownloadfiles.Dto.Output;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FileDto {
    private Integer id;
    private String filename;
    private Date uploadDate;
    private String category;
}
package org.example.block9uploaddownloadfiles.Dto.Output;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FileDto {
    private Integer id;
    private String filename;
    private Date uploadDate;
    private String category;
}
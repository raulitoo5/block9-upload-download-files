package org.example.block9uploaddownloadfiles.Dto.Input;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateFileDto {
    private Integer id;
    private String filename;
    private String category;
}

package org.example.block9uploaddownloadfiles.Dto.Input;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.web.multipart.MultipartFile;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateFileDto {
    MultipartFile file;
    private String category;
}

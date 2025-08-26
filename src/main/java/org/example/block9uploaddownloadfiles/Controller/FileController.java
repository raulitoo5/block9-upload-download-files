package org.example.block9uploaddownloadfiles.Controller;

import org.example.block9uploaddownloadfiles.Service.FileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FileController {

    @Autowired
    private FileService fileService;
}

package org.example.block9uploaddownloadfiles.Configuration;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties("storage")
public class StorageProperties {

    private static final String DEFAULT_DIRECTORY = "C:/temp-files";
    private static final String DEFAULT_DOWNLOAD_DIR = "C:\\Users\\EM2025008013\\Downloads";

    // This variable sets the directory where the files will be store when we use POST endpoint
    public String getLocation(){
        return DEFAULT_DIRECTORY;
    }

    // This variable sets the directory where the files will be downloaded
    // when we use GET endpoints
    public String getDownloadDir(){
        return DEFAULT_DOWNLOAD_DIR;
    }
}


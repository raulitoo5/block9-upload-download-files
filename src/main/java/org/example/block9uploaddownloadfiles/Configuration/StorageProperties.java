package org.example.block9uploaddownloadfiles.Configuration;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties("storage")
public class StorageProperties {

    private static final String DEFAULT_DIRECTORY = "C:/temp-files";

    public String getLocation(){
        return DEFAULT_DIRECTORY;
    }
}

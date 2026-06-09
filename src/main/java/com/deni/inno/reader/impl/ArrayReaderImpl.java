package com.deni.inno.reader.impl;

import com.deni.inno.exception.ArrayException;
import com.deni.inno.reader.ArrayReader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

public class ArrayReaderImpl implements ArrayReader {

    private static final Logger logger = LogManager.getLogger(ArrayReaderImpl.class);

    @Override
    public List<String> readDataFromFile(String dataPath) throws ArrayException {
        URL url = getClass().getClassLoader().getResource(dataPath);
        if (url == null) {
            logger.error("File with path {} is not found", dataPath);
            throw new ArrayException("File is not found");
        }
        try {
            Path filePath = Paths.get(url.toURI());
            return Files.readAllLines(filePath);
        } catch (URISyntaxException | IOException e) {
            logger.error("Problem during reading file : {}", e.getMessage());
            throw new ArrayException("Some problem when reading file", e);
        }
    }
}

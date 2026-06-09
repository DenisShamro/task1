package com.deni.inno.reader;

import com.deni.inno.exception.ArrayException;

import java.util.List;

public interface ArrayReader {

    List<String> readDataFromFile(String dataPath) throws ArrayException;
}

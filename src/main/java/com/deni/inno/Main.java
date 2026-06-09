package com.deni.inno;

import com.deni.inno.entity.ArrayWarehouse;
import com.deni.inno.entity.IntArray;
import com.deni.inno.exception.ArrayException;
import com.deni.inno.observer.ArrayObserver;
import com.deni.inno.observer.impl.ArrayObserverImpl;
import com.deni.inno.parser.ArrayParser;
import com.deni.inno.parser.impl.ArrayParserImpl;
import com.deni.inno.reader.ArrayReader;
import com.deni.inno.reader.impl.ArrayReaderImpl;
import com.deni.inno.validator.ArrayValidator;
import com.deni.inno.validator.impl.ArrayValidatorImpl;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.List;

public class Main {

    private static final Logger logger = LogManager.getLogger(Main.class);

    public static void main(String[] args) throws ArrayException {
        String path = "array_file.txt";

        ArrayReader reader = new ArrayReaderImpl();
        ArrayValidator validator = new ArrayValidatorImpl();
        ArrayParser parser = new ArrayParserImpl();

        List<String> rawStrings = reader.readDataFromFile(path);
        for (String string : rawStrings) {
            boolean isValidString = validator.isValid(string);
            if (isValidString) {
                IntArray intArray = parser.parse(string);
                logger.debug("valid line : " + string);
                logger.info("output array : " + intArray);
            } else {
                logger.warn("invalid line : " + string);
            }
        }

        ArrayObserver observer = new ArrayObserverImpl();

        int[] rawData = {1, 2, 3};
        IntArray myArray = new IntArray(1L, rawData);
        myArray.attach(observer);
        observer.update(myArray);

        logger.info("sum before insert: " + ArrayWarehouse.getInstance().get(1L).get().sum());
        myArray.setElement(0, 10);
        logger.info("sum after insert: " + ArrayWarehouse.getInstance().get(1L).get().sum());

    }
}

package org.example.model;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FileSudokuBoardDao implements Dao<SudokuBoard> {
    private String filePath;
    private static final Logger logger = LoggerFactory.getLogger(FileSudokuBoardDao.class);

    public FileSudokuBoardDao(String filePath) {
        if (!filePath.endsWith(".sudoku")) {
            this.filePath = filePath + ".sudoku";
        } else {
            this.filePath = filePath;
        }
    }

    @Override
    public SudokuBoard read(String name) {
        Path fullPath = Path.of(name);
        try (FileInputStream fis = new FileInputStream(fullPath.toFile());
             ObjectInputStream ois = new ObjectInputStream(fis)) {
            return (SudokuBoard) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            logger.error("IOException or ClassNotFoundException error: ", e);
            return null;
        }
    }


    @Override
    public void write(String name, SudokuBoard obj) {
        Path fullPath = Path.of(name);
        try (FileOutputStream fos = new FileOutputStream(fullPath.toFile());
             ObjectOutputStream oos = new ObjectOutputStream(fos)) {
            oos.writeObject(obj);
        } catch (IOException e) {
            logger.error("IOException error: ", e);
        }
    }

    @Override
    public List<String> names() {
        File folder = new File(filePath).getParentFile();
        if (folder.exists() && folder.isDirectory()) {
            File[] listOfFiles = folder.listFiles();
            if (listOfFiles != null) {
                return Arrays.stream(listOfFiles)
                        .filter(file -> file.isFile() && file.getName().endsWith(".sudoku"))
                        .map(File::getName)
                        .toList();
            }
        }
        return List.of();
    }

    @Override
    public void close() throws Exception {

    }
}

package org.example.model;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.*;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;


public class FileSudokuBoardDao implements Dao<SudokuBoard> {
    private String filePath;
    private static final Logger logger = LoggerFactory.getLogger(FileSudokuBoardDao.class);

    public FileSudokuBoardDao(String filePath) {
        if (!filePath.endsWith(".sudoku")) {
            this.filePath = filePath;
        }
    }

    @Override
    public SudokuBoard read(String name) throws WrongInputException {
        Path fullPath = Path.of(name);
        try (FileInputStream fis = new FileInputStream(fullPath.toFile());
             ObjectInputStream ois = new ObjectInputStream(fis)) {
            return (SudokuBoard) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            throw new WrongInputException("input", e);
        }
    }


    @Override
    public void write(String name, SudokuBoard obj) throws WrongInputException {
        Path fullPath = Path.of(name);
        try (FileOutputStream fos = new FileOutputStream(fullPath.toFile());
             ObjectOutputStream oos = new ObjectOutputStream(fos)) {
            oos.writeObject(obj);
        } catch (IOException e) {
            throw new WrongInputException("input", e);
        }
    }

    @Override
    public List<String> names() {
        File folder = new File(filePath);
        if (folder == null || !folder.exists() || !folder.isDirectory()) {
            logger.error("Ścieżka folderu jest nieprawidłowa: " + filePath);
            return List.of();
        }

        File[] listOfFiles = folder.listFiles();

        if (listOfFiles != null) {
            return Arrays.stream(listOfFiles)
                    .filter(file -> file.isFile() && file.getName().endsWith(".sudoku"))
                    .map(File::getName)
                    .toList();
        }

        return List.of();
    }



    @Override
    public void close() throws Exception {

    }
}

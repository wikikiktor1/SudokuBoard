package org.example.model;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;

public class FileSudokuBoardDao implements Dao<SudokuBoard> {
    private String fileName;
    private String dirPath;

    public FileSudokuBoardDao(String fileName) {
        this.fileName = fileName + ".txt";
        this.dirPath = "boards";
    }

    @Override
    public SudokuBoard read(String name) {
        Path fullPath = Paths.get(dirPath, fileName);

        try (FileInputStream fis = new FileInputStream(fullPath.toFile());
             ObjectInputStream ois = new ObjectInputStream(fis)) {
            return (SudokuBoard) ois.readObject();
        } catch (IOException e) {
            System.err.println(e);
            return null;
        } catch (ClassNotFoundException e) {
            System.err.println(e);
            return null;
        }
    }


    @Override
    public void write(String name, SudokuBoard obj) {
        Path fullPath = Paths.get(dirPath, name + ".txt");
        try {
            Files.createDirectories(fullPath.getParent());
        } catch (IOException e) {
            System.err.println(e);
        }

        try (FileOutputStream fos = new FileOutputStream(fullPath.toFile());
             ObjectOutputStream oos = new ObjectOutputStream(fos)) {
            oos.writeObject(obj);
        } catch (IOException e) {
            System.err.println(e);
        }
    }

    @Override
    public List<String> names() {
        File folder = new File("boards");

        if (folder.exists() && folder.isDirectory()) {
            File[] listOfFiles = folder.listFiles();
            if (listOfFiles != null) {
                return Arrays.stream(listOfFiles)
                        .filter(file -> file.isFile() && file.getName().endsWith(".txt"))
                        .map(file -> file.getName().replace(".txt", ""))
                        .toList();
            }
        }

        return List.of();
    }

    @Override
    public void close() throws Exception {

    }
}

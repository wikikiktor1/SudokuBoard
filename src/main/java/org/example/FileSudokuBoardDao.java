package org.example;

import java.io.*;
import java.nio.file.Path;
import java.util.List;

public class FileSudokuBoardDao implements Dao<SudokuBoard>, AutoCloseable {
    private String fileName;

    public FileSudokuBoardDao(String fileName) {
        this.fileName = fileName + ".txt";
    }

    @Override
    public SudokuBoard read(String name) {
        try (FileInputStream fis = new FileInputStream(name); ObjectInputStream ois = new ObjectInputStream(fis)) {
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
        try (FileOutputStream fos = new FileOutputStream(name); ObjectOutputStream oos = new ObjectOutputStream(fos)) {
                oos.writeObject(obj);
        } catch (IOException e) {
            System.err.println(e);
        }
    }

    @Override
    public List<String> names() {
        return List.of();
    }

    @Override
    public void close() throws Exception {

    }
}

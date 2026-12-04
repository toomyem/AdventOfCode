package utils;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;

public class Input {
  public static List<String> readAllLines(String path) throws IOException {
    try (var reader = new BufferedReader(new FileReader(path))) {
      return reader.readAllLines();
    }
  }

  public static String readLine(String path) throws IOException {
    try (var reader = new BufferedReader(new FileReader(path))) {
      return reader.readLine();
    }
  }
}

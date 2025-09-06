package poo.util2;

import java.io.*;
import poo.file.*;

public class MergeFile {
    public static void main(String... args) {

    }

    public static void main2(String file1, String file2, String file3) throws IOException {

        ObjectFile<Integer> f1 = new ObjectFile<Integer>(file1, ObjectFile.Modo.LETTURA);
        ObjectFile<Integer> f2 = new ObjectFile<Integer>(file2, ObjectFile.Modo.LETTURA);
        ObjectFile<Integer> f3 = new ObjectFile<Integer>(file3, ObjectFile.Modo.SCRITTURA);

        int x;
        int y;
        while (!f1.eof() && !f2.eof()) {
            x = f1.peek();
            y = f2.peek();
            if (x < y) {
                f3.put(x);
                f1.get();
            } else {
                f3.put(y);
                f2.get();
            }
        }
        while (!f1.eof()) {
            f3.put(f1.peek());
            f1.get();
        }
        while (!f2.eof()) {
            f3.put(f2.peek());
            f2.get();
        }
        f1.close();
        f2.close();
        f3.close();
    }
}

package poo.esempi;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Input {
    public static void main(String[] args) throws FileNotFoundException
    {
        File inputFile = new File("input.txt");
        Scanner sc = new Scanner(inputFile);
    }
}

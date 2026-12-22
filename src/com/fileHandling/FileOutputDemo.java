package com.fileHandling;

import java.io.*;

public class FileOutputDemo {
    public static void main(String[] args) throws IOException {
        File f1 = new File("C:\\File_Handling_44\\Java1\\File2.txt");

        FileOutputStream fous = new FileOutputStream(f1);
        fous.write(97);
        String str = "Welcome to Byte Stream";
        byte[] b = str.getBytes();
        fous.write(b);
        fous.close();

        System.out.println("Written successfully!!!");
    }
}

class FileInputDemo {
    public static void main(String[] args) throws IOException {
        File f1 = new File("C:\\File_Handling_44\\Java1\\File2.txt");
        FileInputStream fis = new FileInputStream(f1);

        int i;
        while((i = fis.read()) != -1){
            System.out.print((char) i);
        }
    }
}

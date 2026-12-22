package com.fileHandling;

import java.io.*;

public class FileDemo {
    public static void main(String[] args) throws IOException {

        // File
//        File f1 = new File("C:\\File_Handling_44\\Java1");
//        f1.mkdirs();
//        System.out.println("Folder Created!!!");

        File f1 = new File("C:\\File_Handling_44\\Java1\\File1.txt");
        f1.createNewFile();
        System.out.println("File Created Successfully");

//        System.out.println("Exists : " + f1.exists());
//        System.out.println("GetName : " + f1.getName());
//        System.out.println("GetAbsolutePath : " + f1.getAbsolutePath());
//        System.out.println("CanExecute : " + f1.canExecute());
//        System.out.println("CanRead : " + f1.canRead());
//        System.out.println("CanWrite : " + f1.canWrite());
//        System.out.println("Delete : " + f1.delete());


    }
}

class FileWriterDemo {
    public static void main(String[] args) throws IOException {
        File f1 = new File("C:\\File_Handling_44\\Java1\\File1.txt");
        f1.createNewFile();
        FileWriter fw = new FileWriter(f1);
        BufferedWriter bw = new BufferedWriter(fw);
        bw.write("Welcome to Java FileHandling!!!");
        bw.close();
        fw.close();
        System.out.println("Successfully written");
    }
}

class FileReaderDemo {
    public static void main(String[] args) throws IOException {
        File f1 = new File("C:\\File_Handling_44\\Java1\\File1.txt");
        FileReader fr = new FileReader(f1);
        int i;
        while((i = fr.read()) != -1){
            System.out.print((char)i);
        }
    }
}
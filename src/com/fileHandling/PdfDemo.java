package com.fileHandling;

import java.io.*;

public class PdfDemo {
    public static void main(String[] args) throws IOException {

        FileInputStream fis = new FileInputStream("C:\\Java_Notes\\File Handling - Google Drive.pdf");
        BufferedInputStream bis = new BufferedInputStream(fis);

        FileOutputStream fous = new FileOutputStream("C:\\File_Handling_44\\Java1\\File_Notes.pdf");
        BufferedOutputStream bous = new BufferedOutputStream(fous);
        int i;
        while((i = bis.read()) != -1){
            bous.write(i);
        }

        bous.close();
        fous.close();

        bis.close();
        fis.close();

        System.out.println("Copied Successfully");

    }
}

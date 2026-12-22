package com.fileHandling;

import java.io.*;

public class ImageDemo {
    public static void main(String[] args) throws IOException {
        FileInputStream fis = new FileInputStream("C:\\Users\\susee\\OneDrive\\Pictures\\Spiderman.jpg");
        BufferedInputStream bis = new BufferedInputStream(fis);

        FileOutputStream fous = new FileOutputStream("C:\\File_Handling_44\\Java1\\CopiedImage.jpg");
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



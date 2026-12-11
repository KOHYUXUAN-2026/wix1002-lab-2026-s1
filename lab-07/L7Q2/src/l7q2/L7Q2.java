/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package l7q2;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.util.Scanner;

public class L7Q2 {
    public static void main(String[] args) {
        try {
            // new URL(String) is deprecated since JDK 20; URI.create(...).toURL() is the replacement.
            // The worksheet's http://www.fsktm.um.edu.my no longer exists; the faculty site is now:
            URL u = URI.create("https://fsktm.um.edu.my").toURL();
            URLConnection cnn = u.openConnection();
            cnn.setConnectTimeout(10000);   // give up after 10 seconds instead of waiting forever
            cnn.setReadTimeout(10000);
            
            
            InputStream stream = cnn.getInputStream();
            Scanner in = new Scanner(stream);
            PrintWriter out = new PrintWriter(new FileOutputStream("index.htm"));

            int lines = 0;
            while (in.hasNextLine()) {          // copy the page line by line
                out.println(in.nextLine());
                lines++;
            }
            in.close();
            out.close();
            System.out.println(lines + " lines written to index.htm");
        } catch (IOException e) {
            System.out.println("IO Error:" + e.getMessage());
        }
    }
}
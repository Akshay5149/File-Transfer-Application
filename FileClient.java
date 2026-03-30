import java.io.*;
import java.net.*;
import java.util.Scanner;

public class FileClient {

  private static final String SERVER_IP = "localhost";
  private static final int PORT = 5000;

  public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);

    try {
      System.out.print("Enter file path: ");
      String filePath = sc.nextLine();

      File file = new File(filePath);

      if (!file.exists()) {
        System.out.println("File not found!");
        return;
      }

      Socket socket = new Socket(SERVER_IP, PORT);
      System.out.println("Connected to server");

      DataOutputStream dos = new DataOutputStream(socket.getOutputStream());

      // send file name
      dos.writeUTF(file.getName());

      FileInputStream fis = new FileInputStream(file);

      byte[] buffer = new byte[4096];
      int bytesRead;

      // send file data
      while ((bytesRead = fis.read(buffer)) != -1) {
        dos.write(buffer, 0, bytesRead);
      }

      System.out.println("File sent successfully!");

      fis.close();
      dos.close();
      socket.close();
      sc.close();

    } catch (Exception e) {
      e.printStackTrace();
    }
  }
}
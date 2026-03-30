import java.io.*;
import java.net.*;

public class FileServer {

  private static final int PORT = 5000;
  private static final String SAVE_DIR = "received_files/";

  public static void main(String[] args) {

    try {
      // folder create if not exists
      File dir = new File(SAVE_DIR);
      if (!dir.exists())
        dir.mkdir();

      ServerSocket serverSocket = new ServerSocket(PORT);
      System.out.println("Server started... Waiting for client");

      Socket socket = serverSocket.accept();
      System.out.println("Client connected");

      // receive file name
      DataInputStream dis = new DataInputStream(socket.getInputStream());

      String fileName = dis.readUTF();    

      FileOutputStream fos = new FileOutputStream(SAVE_DIR + fileName);

      byte[] buffer = new byte[4096];
      int bytesRead;

      // receive file data
      while ((bytesRead = dis.read(buffer)) > 0) {
        fos.write(buffer, 0, bytesRead);
      }

      System.out.println("File received successfully!");

      fos.close();
      dis.close();
      socket.close();
      serverSocket.close();

    } catch (Exception e) {
      e.printStackTrace();
    }
  }
}
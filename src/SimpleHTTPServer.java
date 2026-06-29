import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Date;

public class SimpleHTTPServer {

  public static void main(String[] args) throws Exception {
    final ServerSocket server = new ServerSocket(8080);
    System.out.println("Listening for connection on port 8080 ....");
    while (true){
      try (Socket socket = server.accept()){
        BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        
        String requestLine = reader.readLine();
        System.out.println(requestLine);

        String[] parts = requestLine.split(" ");

        String method = parts[0];
        String path = parts[1];
        String version = parts[2];

        System.out.println("Method : " + method);
        System.out.println("Path   : " + path);
        System.out.println("Version: " + version);

        String line;

        while(!(line = reader.readLine()).isEmpty()){
          System.out.println(line);
        }

        Date today = new Date();
        String httpResponse = "HTTP/1.1 200 OK\r\n\r\n" + today;
        socket.getOutputStream().write(httpResponse.getBytes("UTF-8"));

      }

    }
  }

}
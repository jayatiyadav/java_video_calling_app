import java.io.*;
import java.net.*;
import org.opencv.core.*;
import org.opencv.highgui.*;
import org.opencv.imgcodecs.*;

public class Server {
    static { System.loadLibrary(Core.NATIVE_LIBRARY_NAME); }

    public static void main(String[] args) throws Exception {

        ServerSocket serverSocket = new ServerSocket(5000);
        System.out.println("Waiting for client...");

        Socket socket = serverSocket.accept();
        System.out.println("Client connected");

        DataInputStream dis = new DataInputStream(socket.getInputStream());

        while (true) {
            int length = dis.readInt();

            byte[] data = new byte[length];
            dis.readFully(data);

            Mat frame = Imgcodecs.imdecode(new MatOfByte(data), Imgcodecs.IMREAD_COLOR);

            HighGui.imshow("Receiving Video", frame);

            if (HighGui.waitKey(1) == 27)
                break;
        }

        socket.close();
        serverSocket.close();
    }
}
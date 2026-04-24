import java.io.*;
import java.net.*;
import org.opencv.core.*;
import org.opencv.videoio.*;
import org.opencv.imgcodecs.*;

public class Client {

    static { System.loadLibrary(Core.NATIVE_LIBRARY_NAME); }

    public static void main(String[] args) throws Exception {

        Socket socket = new Socket("localhost", 5000);

        DataOutputStream dos = new DataOutputStream(socket.getOutputStream());

        VideoCapture camera = new VideoCapture(0);

        Mat frame = new Mat();
        MatOfByte buffer = new MatOfByte();

        while (true) {

            camera.read(frame);

            Imgcodecs.imencode(".jpg", frame, buffer);

            byte[] data = buffer.toArray();

            dos.writeInt(data.length);
            dos.write(data);
        }
    }
}
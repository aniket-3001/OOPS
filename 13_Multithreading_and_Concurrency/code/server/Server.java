import java.io.*;
import java.net.*;
import java.util.concurrent.*;

/** The lecture's server, fixed so that it compiles, with a thread pool; ServerDemo starts it on a free port and connects 3 clients. */
class ConnectionHandler implements Runnable {
    private final Socket connection;
    ConnectionHandler(Socket connection) { this.connection = connection; }
    @Override public void run() {                                    // run() cannot declare IOException: handle it inside
        try (DataOutputStream out = new DataOutputStream(connection.getOutputStream()); Socket c = connection) {
            out.writeUTF("Hello Client from " + Thread.currentThread().getName() + "!!");
        } catch (IOException e) { e.printStackTrace(); }
    }
}

public class Server {
    public static void main(String[] args) throws Exception {
        ServerSocket me = new ServerSocket(0);                       // 0 = any free port
        int port = me.getLocalPort();
        ExecutorService exec = Executors.newFixedThreadPool(2);
        Thread acceptor = new Thread(() -> {
            try { for (int i = 0; i < 3; i++) exec.execute(new ConnectionHandler(me.accept())); }   // a task per client, not a thread per client
            catch (IOException e) { e.printStackTrace(); }
        });
        acceptor.start();
        for (int i = 0; i < 3; i++) {                                // three clients (the lecture's Client class does the same)
            try (Socket server = new Socket("localhost", port); DataInputStream in = new DataInputStream(server.getInputStream())) {
                System.out.println("Client " + i + " just connected to " + server.getRemoteSocketAddress().toString().replaceAll(":\\d+", ":PORT") + " ; server says " + in.readUTF().replaceAll("pool-\\d+-thread-\\d+", "pool thread"));
            }
        }
        acceptor.join(); exec.shutdown(); me.close();
    }
}

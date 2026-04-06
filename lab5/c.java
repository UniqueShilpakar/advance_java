Q3: Send Two Numbers → Get Product
💻 Interface
import java.rmi.*;

public interface MultiplyService extends Remote {
    public int multiply(int a, int b) throws RemoteException;
}
💻 Server Implementation
import java.rmi.server.*;
import java.rmi.*;

public class MultiplyServiceImpl extends UnicastRemoteObject implements MultiplyService {

    public MultiplyServiceImpl() throws RemoteException {}

    public int multiply(int a, int b) throws RemoteException {
        return a * b;
    }
}
💻 Server
import java.rmi.*;

public class MultiplyServer {
    public static void main(String[] args) {
        try {
            MultiplyService obj = new MultiplyServiceImpl();
            Naming.rebind("rmi://localhost/MultiplyService", obj);
            System.out.println("Server Ready...");
        } catch(Exception e) {
            System.out.println(e);
        }
    }
}
💻 Client
import java.rmi.*;

public class MultiplyClient {
    public static void main(String[] args) {
        try {
            MultiplyService obj = (MultiplyService) Naming.lookup("rmi://localhost/MultiplyService");

            int result = obj.multiply(5, 4);
            System.out.println("Product = " + result);

        } catch(Exception e) {
            System.out.println(e);
        }
    }
}
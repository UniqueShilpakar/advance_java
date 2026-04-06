💻 1. Remote Interface
import java.rmi.*;

public interface StringService extends Remote {
    public int getLength(String str) throws RemoteException;
}
💻 2. Server Implementation
import java.rmi.*;
import java.rmi.server.*;

public class StringServiceImpl extends UnicastRemoteObject implements StringService {

    public StringServiceImpl() throws RemoteException {}

    public int getLength(String str) throws RemoteException {
        return str.length();
    }
}
💻 3. Server Program
import java.rmi.*;

public class Server {
    public static void main(String[] args) {
        try {
            StringService obj = new StringServiceImpl();
            Naming.rebind("rmi://localhost/StringService", obj);
            System.out.println("Server Ready...");
        } catch(Exception e) {
            System.out.println(e);
        }
    }
}
💻 4. Client Program
import java.rmi.*;

public class Client {
    public static void main(String[] args) {
        try {
            StringService obj = (StringService) Naming.lookup("rmi://localhost/StringService");

            String str = "unique_shilpakar";
            int len = obj.getLength(str);

            System.out.println("Length = " + len);

        } catch(Exception e) {
            System.out.println(e);
        }
    }
}
Interface
import java.rmi.*;

public interface CircleService extends Remote {
    public double getArea(double r) throws RemoteException;
}
💻 Server Implementation
import java.rmi.server.*;
import java.rmi.*;

public class CircleServiceImpl extends UnicastRemoteObject implements CircleService {

    public CircleServiceImpl() throws RemoteException {}

    public double getArea(double r) throws RemoteException {
        return 3.14 * r * r;
    }
}
💻 Client Code
import java.rmi.*;

public class CircleClient {
    public static void main(String[] args) {
        try {
            CircleService obj = (CircleService) Naming.lookup("rmi://localhost/CircleService");

            double area = obj.getArea(5);
            System.out.println("Area = " + area);

        } catch(Exception e) {
            System.out.println(e);
        }
    }
}
🖥️ Output:
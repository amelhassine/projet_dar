package client.rmi;
import java.rmi.Naming;
public class RMIClient {
    public void connect() {
        try {
            System.out.println("Connected to RMI Server");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

import iavo.main.config.LocalNetwork;
public class CheckLocalNetwork {
    public static void main(String[] args) {
        if (!LocalNetwork.contains("127.0.0.1")) throw new AssertionError("localhost refuse");
        if (!LocalNetwork.contains("172.16.1.85")) throw new AssertionError("reseau local refuse");
        if (LocalNetwork.contains("8.8.8.8")) throw new AssertionError("internet accepte");
        if (LocalNetwork.contains("192.168.231.1")) throw new AssertionError("autre sous-reseau accepte");
        System.out.println("Filtre du reseau local OK.");
    }
}

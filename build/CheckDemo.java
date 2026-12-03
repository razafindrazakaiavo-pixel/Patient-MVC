import iavo.main.service.UserService;
public class CheckDemo {
    public static void main(String[] args) throws Exception {
        UserService users = new UserService();
        for (String login : new String[]{"demo.medecin", "demo.aina", "demo.mamy", "demo.voahangy"}) {
            if (users.login(login, "DemoMedical123!") == null) throw new AssertionError(login);
        }
        System.out.println("Les quatre comptes de demonstration sont valides.");
    }
}

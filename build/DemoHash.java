import iavo.main.service.PasswordService;
public class DemoHash {
    public static void main(String[] args) throws Exception {
        System.out.print(PasswordService.hash("DemoMedical123!"));
    }
}

import iavo.main.service.QrCodeService;
import com.google.zxing.*;
import com.google.zxing.common.HybridBinarizer;
import java.awt.image.BufferedImage;
import java.nio.file.*;
import javax.imageio.ImageIO;

public class CheckQr {
    public static void main(String[] args) throws Exception {
        String id = "7c723081-45be-4d68-9ba8-cfa717fd7d01";
        QrCodeService service = new QrCodeService();
        Path path = service.getOrCreate(id);
        BufferedImage image = ImageIO.read(path.toFile());
        int[] pixels = image.getRGB(0, 0, image.getWidth(), image.getHeight(), null, 0, image.getWidth());
        BinaryBitmap bitmap = new BinaryBitmap(new HybridBinarizer(new RGBLuminanceSource(image.getWidth(), image.getHeight(), pixels)));
        String decoded = new MultiFormatReader().decode(bitmap).getText();
        if (!("http://172.16.1.85:8081/Medical/api/patient?id=" + id).equals(decoded)) throw new AssertionError("Contenu du QR code incorrect : " + decoded);
        if (!path.equals(service.getOrCreate(id))) throw new AssertionError("Fichier non reutilise");
        try { service.getOrCreate("../invalid"); throw new AssertionError("ID invalide accepte"); }
        catch (IllegalArgumentException expected) { }
        System.out.println("QR code genere, relu et decode : identifiant correct.");
    }
}



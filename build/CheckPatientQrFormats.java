import iavo.main.service.QrCodeService;
import iavo.main.config.PublicUrl;
import iavo.main.model.PatientId;
import com.google.zxing.*;
import com.google.zxing.common.HybridBinarizer;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;

public class CheckPatientQrFormats {
    public static void main(String[] args) throws Exception {
        QrCodeService qr = new QrCodeService();
        for (String id : new String[]{"2", "7c723081-45be-4d68-9ba8-cfa717fd7d01"}) {
            BufferedImage image = ImageIO.read(qr.getOrCreate(id).toFile());
            int[] pixels = image.getRGB(0, 0, image.getWidth(), image.getHeight(), null, 0, image.getWidth());
            BinaryBitmap bitmap = new BinaryBitmap(new HybridBinarizer(new RGBLuminanceSource(image.getWidth(), image.getHeight(), pixels)));
            String actual = new MultiFormatReader().decode(bitmap).getText();
            if (!PublicUrl.patient(id).equals(actual)) throw new AssertionError("URL incorrecte : " + id);
        }
        for (String invalid : new String[]{"../2", "1/2", "hello", "", "2?x=1"}) {
            if (PatientId.isValid(invalid)) throw new AssertionError("Identifiant invalide accepté : " + invalid);
        }
        System.out.println("Generation et decodage verifies pour ID numerique et UUID ; valeurs invalides refusees.");
    }
}

import iavo.main.config.Database;
import iavo.main.dao.PatientDao;
import iavo.main.model.Patient;
import iavo.main.model.User;
import iavo.main.service.PatientService;
import iavo.main.service.UserService;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.UUID;

public class CheckMariaDb {
    public static void main(String[] args) throws Exception {
        String suffix = UUID.randomUUID().toString();
        String doctorLogin = "test-docteur-" + suffix;
        String patientLogin = "test-patient-" + suffix;
        String password = "motdepasse-test-123";
        Patient patient = new Patient();
        PatientService patients = new PatientService();
        UserService users = new UserService();
        try {
            users.createDoctor(doctorLogin, password);
            if (users.login(doctorLogin, password) == null || users.login(doctorLogin, "incorrect") != null) {
                throw new AssertionError("Connexion medecin");
            }
            patient.nom = "Test";
            patient.prenom = "Patient";
            patient.naissance = "2000-01-01";
            patient.genre = "Autre";
            patient.adresse = "";
            patient.telephone = "";
            patients.save(patient, patientLogin, password);
            User account = users.login(patientLogin, password);
            if (account == null || !patient.id.equals(account.patientId) || patients.get(patient.id) == null) {
                throw new AssertionError("Creation et lecture");
            }
            patient.nom = "Modifie";
            patients.save(patient, "", null);
            if (!"Modifie".equals(patients.get(patient.id).nom)) throw new AssertionError("Modification");
            Patient duplicate = new Patient();
            duplicate.nom = patient.nom; duplicate.prenom = patient.prenom; duplicate.naissance = patient.naissance;
            duplicate.genre = patient.genre; duplicate.adresse = ""; duplicate.telephone = "";
            try {
                patients.save(duplicate, patientLogin, password);
                throw new AssertionError("Doublon accepte");
            } catch (IllegalArgumentException expected) {
                if (patients.get(duplicate.id) != null) throw new AssertionError("Transaction non annulee");
            }
            patients.delete(patient.id);
            if (patients.get(patient.id) != null || users.login(patientLogin, password) != null) {
                throw new AssertionError("Suppression en cascade");
            }
            System.out.println("MariaDB : connexion, CRUD, doublon et suppression en cascade OK.");
        } finally {
            if (patient.id != null) new PatientDao().delete(patient.id);
            try (Connection connection = Database.open();
                 PreparedStatement statement = connection.prepareStatement("DELETE FROM utilisateur WHERE login = ?")) {
                statement.setString(1, doctorLogin);
                statement.executeUpdate();
            }
        }
    }
}

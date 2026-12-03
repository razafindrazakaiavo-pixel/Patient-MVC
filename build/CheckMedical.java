import iavo.main.Store;
public class CheckMedical {
 public static void main(String[] args) throws Exception {
  Store.doctor("doc", "motdepasse123");
  if(Store.login("doc","incorrect")!=null || Store.login("doc","motdepasse123")==null) throw new AssertionError("auth");
  Store.Patient p=new Store.Patient(); p.nom="Rakoto";p.prenom="Naina";p.naissance="2000-01-01";p.genre="Femme";
  Store.save(p,"patient", "motdepasse123");
  if(p.id==null || !p.id.equals(Store.login("patient","motdepasse123").patientId) || Store.list().size()!=1) throw new AssertionError("creation");
  p.nom="Rabe";Store.save(p,"",null);if(!Store.get(p.id).nom.equals("Rabe"))throw new AssertionError("modification");
  Store.delete(p.id);if(Store.get(p.id)!=null || Store.login("patient","motdepasse123")!=null)throw new AssertionError("suppression");
  System.out.println("Authentification, creation, lecture, modification et suppression OK");
 }
}

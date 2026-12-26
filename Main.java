import Controller.PlanningController;
import Controller.PersonneController;
import DAO.ExamenDao;
import DAO.EquipementDao;
import DAO.FactureDao;
import DAO.ManipulateurDao;
import DAO.MedecinDao;
import DAO.PatientDao;
import DAO.RdvDao;
import DAO.SalleDao;
import Service.ConflitService;
import Service.EquipementService;
import Service.FactureService;
import Service.ManipService;
import Service.MedecinService;
import Service.RemunerationService;
import Service.RendezVousService;
import View.MenuPersonneUI;

public class Main {
    public static void main(String[] args) {
        MedecinDao medecinDao = new MedecinDao();
        ManipulateurDao manipulateurDao = new ManipulateurDao();
        RdvDao rdvDao = new RdvDao();
        ExamenDao examenDao = new ExamenDao();
        EquipementDao equipementDao = new EquipementDao();
        SalleDao salleDao = new SalleDao();
        PatientDao patientDao = new PatientDao();
        FactureDao factureDao = new FactureDao();

        MedecinService medecinService = new MedecinService(medecinDao, rdvDao);
        ManipService manipService = new ManipService(manipulateurDao, rdvDao);
        RemunerationService remunerationService = new RemunerationService(
                medecinDao, rdvDao, examenDao, manipulateurDao);

        ConflitService conflitService = new ConflitService(
                rdvDao, equipementDao, salleDao, manipulateurDao, patientDao);
        EquipementService equipementService = new EquipementService(
                equipementDao, rdvDao, salleDao);
        FactureService factureService = new FactureService(
                factureDao, rdvDao, examenDao, patientDao);
        RendezVousService rendezVousService = new RendezVousService(
                rdvDao, conflitService, equipementService, factureService,
                patientDao, medecinDao, manipulateurDao, salleDao, examenDao);
        PlanningController planningController =
                new PlanningController(rendezVousService, conflitService);

        PersonneController controller = new PersonneController(
                medecinService, manipService, remunerationService);

        MenuPersonneUI menu = new MenuPersonneUI(controller);
        menu.start();
    }
}

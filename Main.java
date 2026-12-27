import Controller.PlanningController;
import Controller.PersonneController;
import Controller.MainController;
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


public class Main {
    public static void main(String[] args) {
        MainController mainController = new MainController();
        mainController.lancer();
    }
}

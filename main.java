import Controller.PersonneController;
import DAO.ExamenDao;
import DAO.ManipulateurDao;
import DAO.MedecinDao;
import DAO.RdvDao;
import Service.ManipService;
import Service.MedecinService;
import Service.RemunerationService;
import View.MenuPersonneUI;

public class Main {
    public static void main(String[] args) {
        MedecinDao medecinDao = new MedecinDao();
        ManipulateurDao manipulateurDao = new ManipulateurDao();
        RdvDao rdvDao = new RdvDao();
        ExamenDao examenDao = new ExamenDao();

        MedecinService medecinService = new MedecinService(medecinDao, rdvDao);
        ManipService manipService = new ManipService(manipulateurDao, rdvDao);
        RemunerationService remunerationService = new RemunerationService(
                medecinDao, rdvDao, examenDao, manipulateurDao);
        PersonneController controller = new PersonneController(
                medecinService, manipService, remunerationService);

        MenuPersonneUI menu = new MenuPersonneUI(controller);
        menu.start();
    }
}

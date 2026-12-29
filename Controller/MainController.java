package Controller;
import DAO.*;
import Service.*;

import java.util.Scanner;
import View.MenuPrincipal;

public class MainController {
    private MenuPrincipal menuPrincipal;
    private final Scanner clavier;
    public MainController(){
        //1.DAO:on va creer les instances des dao
        PatientDao patientDao=new PatientDao();
        MedecinDao medecinDao=new MedecinDao();
        ManipulateurDao manipulateurDao=new ManipulateurDao();
        FactureDao factureDao=new FactureDao();
        ExamenDao examenDao=new ExamenDao();
        RdvDao rdvDao=new RdvDao();
        CompteRenduDao compteRenduDao=new CompteRenduDao();
        PaiementDao paiementDao=new PaiementDao();
        EquipementDao equipementDao=new EquipementDao();
        SalleDao salleDao=new SalleDao();
        JustificatifEquipementDao justificatifEquipementDao=new JustificatifEquipementDao();
        //2.Services:on cree les services ,en les instancies en leur passant les dao dans leur constructeur
        PatientService patientService=new PatientService(patientDao, rdvDao, factureDao, paiementDao, examenDao);
        MedecinService medecinService=new MedecinService(medecinDao, rdvDao);
        ManipService manipService=new ManipService(manipulateurDao, rdvDao);
        FactureService factureService=new FactureService(factureDao, rdvDao, examenDao, patientDao);
        Examenservice examenservice=new Examenservice(examenDao,rdvDao);
        ConflitService conflitService=new ConflitService(rdvDao, equipementDao, salleDao, manipulateurDao, patientDao);
        EquipementService equipementService=new EquipementService(equipementDao, rdvDao, salleDao,justificatifEquipementDao);
        CompteRenduService compteRenduService=new CompteRenduService(compteRenduDao, rdvDao);
        PaiementService paiementService=new PaiementService(paiementDao, factureDao, patientDao);
        SalleService salleService=new SalleService(salleDao, equipementDao, rdvDao);
        RendezVousService rendezVousService =new RendezVousService(rdvDao, conflitService, equipementService, factureService, patientDao, medecinDao, manipulateurDao, salleDao, examenDao);
        RemunerationService remunerationService=new RemunerationService(medecinDao, rdvDao, examenDao, manipulateurDao);
        ComptabiliteService comptabiliteService=new ComptabiliteService(factureDao, paiementDao, remunerationService);
        //3.controleurs:
        PatientController patientController=new PatientController(patientService);
        PersonneController personneController=new PersonneController(medecinService, manipService, remunerationService);
        MaterielController materielController=new MaterielController(equipementService, salleService);
        PlanningController planningController=new PlanningController(rendezVousService, conflitService);
        ExamenController examenController=new ExamenController(examenservice);
        ComptabiliteController comptabiliteController=new ComptabiliteController(comptabiliteService);
        FacturationController facturationController=new FacturationController(factureService, compteRenduService, paiementService);
        //4.Menu principal:
        this.clavier=new Scanner(System.in);
        this.menuPrincipal=new MenuPrincipal(patientController,personneController,planningController,examenController,facturationController,materielController,comptabiliteController,clavier);
        
        

    }
    public void lancer(){
        menuPrincipal.start();
        clavier.close();//fermé une seule fois a la sortie de l'app
    }


}

package Controller;

import Service.ComptabiliteService ;
import Service.ExceptionsServices.ValidationException;

import java.time.YearMonth;

public class ComptabiliteController {
    private ComptabiliteService comptabiliteService;

    public ComptabiliteController(ComptabiliteService comptabiliteService) {
        this.comptabiliteService = comptabiliteService;
    }
    public String bilanMensuel(YearMonth mois){
        try{
            return comptabiliteService.bilanMensuel(mois);
        }catch(ValidationException e){
            return e.getMessage();
        }

       

    }

}

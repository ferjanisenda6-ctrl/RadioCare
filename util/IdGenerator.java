package util;
import java.util.List;
import java.util.function.Function;//pour qu'on puisse passser en parametre une fonction

public class IdGenerator {
    //Generer un Id de la forme PREFIXE-001....
    public static <T> String genererIdString(String prefixe,List<T> elements,Function<T,String> getId){
        int max=0;//si le fichier JSON est vide
        for(T element :elements){
            String id=getId.apply(element);//on appelle le getter sur l'objet pour obtenir son id;
            if(id!=null && id.startsWith(prefixe+"-")){
                try{
                    int num=Integer.parseInt(id.replace(prefixe+"-",""));//on va vider le prefixe- pour obtenir juste les 3 chiffres("001")et les convertit on un entier (1)
                    if(num>max){
                        max=num;
                    }

                }catch(NumberFormatException e){
                    //ignorer les Ids qui ne respecte pas ce format
                }
 
            }
        }
        return String.format("%s-%03d", prefixe,max+1);
    }

    //generer un Id entier auto-incrementé:
    public static <T>int genererIdInt(List<T> elements,Function<T,Integer> getId){
        int max=0;
        for(T element: elements){
            Integer id=getId.apply(element);
            if(id!=null && id>max){
                max=id;
            }
        }
        return max+1;
    }

}

import javax.annotation.processing.SupportedSourceVersion;
import java.util.Scanner;

public class Joc {
    static Scanner sc = new Scanner(System.in);
    /*

    PROBLEMA4. Joc de nombres
Fes un joc capaç de generar un nombre aleatori. A continuació pots demanar un intent
d’encert. El programa ha de comprovar que s’ha encertat. Possibles funcions:
generarNumeroAleatori(), demanarIntent(), comprovarNumero(secret, intent)


     */

    public static void main(String[] args) {
    }

    public static int numAleatori(){
        return (int) (Math.random() * 100);
    }

    public int demanarIntent(){
        System.out.println("fallaste prueba de nuevo: ");
        return sc.nextInt();
    }

    public int comprobar(int intent, int secret){
        return intent - secret;
    }
}

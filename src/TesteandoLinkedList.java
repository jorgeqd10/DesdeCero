import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

public class TesteandoLinkedList {

    public static void main(String args[]){
        Map<Integer, String> criptos = new HashMap<>();
        criptos.put(1, "bitcoin");
        criptos.put(2, "etherum");
        criptos.put(3, "litecoin");
        System.out.println(criptos.get(2));
        LinkedList<String> lista1 = new LinkedList<String>();
        lista1.add("Juan");
        lista1.add("pedro");
        lista1.add("macario");
        System.out.println(lista1);
        lista1.add(1, "ana");
        System.out.println(lista1);
        lista1.set(1, "petra");
        System.out.println(lista1);

    }
}

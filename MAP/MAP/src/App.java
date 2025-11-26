import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");

        Map<Integer, String> map = new TreeMap<>();
        //Map<Integer, String> map = new LinkedHashMap<>();
        //Map<Integer, String> map = new HashMap<>();

        map.put(1, "Mouse");
        map.put(2, "Teclado");
        map.put(3, "Botoncito");
        map.put(1, "Mouse Gamer");
        map.put(10, "text");

        System.out.println(map);
        String value = map.get(10);
        System.out.println(value);

        boolean exist = map.containsKey(2);
        System.out.println("Existe la key 2"+ exist);

        for (Map.Entry<Integer,String> entry : map.entrySet()) {

            System.out.println("la key es: " + entry.getKey() + " El valor es " + entry.getValue());
            
        }

        int size = map.size();
        System.out.println("El tamaño es " + size);
    }
}

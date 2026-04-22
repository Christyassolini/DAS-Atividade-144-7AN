package src;

import src.controller.CompraController;

import java.util.HashMap;
import java.util.Map;

public class Main {

    public static void main(String[] args) {

        CompraController controller = new CompraController();

        // simulando request
        Map<String, Object> request = new HashMap<>();
        request.put("valor", 150.0);
        request.put("tipo_cliente", "VIP");

        Map<String, Object> response = controller.calcularTotal(request);

        System.out.println("Resultado: " + response);
    }
}
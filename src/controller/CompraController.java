package src.controller;

import src.domain.Compra;
import src.repository.CompraRepository;
import src.usecase.CalcularCompraUseCase;

import java.util.HashMap;
import java.util.Map;

public class CompraController {

    private CalcularCompraUseCase useCase;

    public CompraController() {
        this.useCase = new CalcularCompraUseCase(new CompraRepository());
    }

    public Map<String, Object> calcularTotal(Map<String, Object> request) {
        Map<String, Object> response = new HashMap<>();

        try {
            Double valor = (Double) request.get("valor");
            String tipoCliente = (String) request.get("tipo_cliente");

            Compra compra = new Compra(valor, tipoCliente);
            double valorFinal = useCase.executar(compra);

            response.put("valor_original", valor);
            response.put("tipo_cliente", tipoCliente);
            response.put("valor_final", valorFinal);
            response.put("status_code", 200);

            return response;

        } catch (Exception e) {
            response.put("erro", e.getMessage());
            response.put("status_code", 500);
            return response;
        }
    }
}
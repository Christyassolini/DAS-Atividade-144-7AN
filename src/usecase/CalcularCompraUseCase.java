package src.usecase;

import src.domain.Compra;
import src.repository.CompraRepository;

public class CalcularCompraUseCase {

    private CompraRepository repository;

    public CalcularCompraUseCase(CompraRepository repository) {
        this.repository = repository;
    }

    public double executar(Compra compra) {
        return compra.calcularTotal(
                repository.getDescontoVip(),
                repository.getDescontoVolume(),
                repository.getValorMinimo()
        );
    }
}
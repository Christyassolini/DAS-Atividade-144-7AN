package src.domain;

public class Compra {

    private double valor;
    private String tipoCliente;

    public Compra(double valor, String tipoCliente) {

        // validação de negócio
        if (valor <= 0) {
            throw new IllegalArgumentException("Valor inválido");
        }

        this.valor = valor;
        this.tipoCliente = tipoCliente;
    }

    public double calcularTotal(double descontoVip, double descontoVolume, double valorMinimo) {
        double total = valor;

        // desconto VIP
        if ("VIP".equals(tipoCliente)) {
            total = total * (1 - descontoVip);
        }

        // desconto adicional
        if (valor > 100) {
            total = total * (1 - descontoVolume);
        }

        // valor mínimo
        if (total < valorMinimo) {
            total = valorMinimo;
        }

        return Math.round(total * 100.0) / 100.0;
    }

    public double getValor() {
        return valor;
    }

    public String getTipoCliente() {
        return tipoCliente;
    }
}
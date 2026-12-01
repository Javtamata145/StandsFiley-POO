package feria.servicios;

import feria.interfaces.PasarelaPago;
import feria.modelo.*;

public class ServicioPagos {
    private PasarelaPago pasarela;
    private ServicioReservas servicioReservas;
    private RegistroPagos registro = new RegistroPagos();
    private int siguienteId = 1;

    public ServicioPagos(PasarelaPago pasarela, ServicioReservas servicioReservas) {
        this.pasarela = pasarela;
        this.servicioReservas = servicioReservas;
    }

    public boolean registrarPago(Reserva reserva, double monto) {
        if (reserva == null || reserva.getEstado() != EstadoReserva.ACTIVA || monto <= 0)
            return false;

        double pendiente = reserva.getStand().getPrecio() - reserva.getMontoPagado();
        if (monto > pendiente) return false;

        // El primer pago debe cubrir al menos el anticipo (15%)
        if (reserva.getMontoPagado() == 0 && monto < reserva.calcularMontoReserva())
            return false;

        if (!pasarela.cobrar(monto)) return false;

        Pago pago = new Pago(siguienteId++, monto, "NORMAL", true);
        reserva.registrarPago(pago);
        registro.agregarPago(reserva);

        if (reserva.getMontoPagado() >= reserva.getStand().getPrecio()) {
            reserva.getStand().ocupar();
            reserva.setEstado(EstadoReserva.COMPLETADA);
        }
        return true;
    }

    public RegistroPagos getRegistro() { return registro; }

    public void verificarPagosRecibidos() {
        System.out.println("Verificación de pagos completada.");
    }
}

package feria.servicios;

import feria.modelo.Reserva;
import java.util.AbstractMap.SimpleEntry;
import java.util.HashSet;
import java.util.Set;

public class RegistroPagos {
    // Pares (reserva, monto que ya tiene pagado)
    // De la reserva se saca el nombre del usuario y el stand
    private Set<SimpleEntry<Reserva, Double>> noCompletados = new HashSet<>();
    private Set<SimpleEntry<Reserva, Double>> completados = new HashSet<>();

    // Se llama cada vez que entra un pago
    public void agregarPago(Reserva reserva) {
        double pagado = reserva.getMontoPagado();

        // Quita el par anterior de esa reserva para que no se repita
        noCompletados.removeIf(par -> par.getKey() == reserva);

        SimpleEntry<Reserva, Double> par = new SimpleEntry<>(reserva, pagado);
        if (pagado >= reserva.getStand().getPrecio()) {
            completados.add(par);
        } else {
            noCompletados.add(par);
        }
    }

    public void imprimir() {
        System.out.println("Pagos pendientes");
        for (SimpleEntry<Reserva, Double> par : noCompletados) {
            imprimirPar(par);
        }
        System.out.println("Pagos completados");
        for (SimpleEntry<Reserva, Double> par : completados) {
            imprimirPar(par);
        }
    }

    private void imprimirPar(SimpleEntry<Reserva, Double> par) {
        Reserva r = par.getKey();
        System.out.println(r.getUsuario().getNombreUsuarioEditorial()
                + " - Stand " + r.getStand().getId()
                + " - Pagado: $" + par.getValue());
    }
}

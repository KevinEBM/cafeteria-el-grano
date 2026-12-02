package co.cue.cafeteria.producto;

import java.util.List;

/** Resumen del inventario: cuántos productos, cuántas unidades, cuánto valen y cuántos están agotados. */
public record ResumenInventario(int productos, int unidades, long valorInventario, int agotados) {

    public static ResumenInventario de(List<Producto> lista) {
        int productos = 0;
        int unidades = 0;
        long valorInventario = 0;
        int agotados = 0;

        for (Producto producto : lista) {
            productos = productos + 1;
            unidades = unidades + producto.getStock();
            // Se convierte a long ANTES de multiplicar; si no, la cuenta se hace en int y se desborda
            valorInventario = valorInventario + (long) producto.getPrecio() * producto.getStock();
            if (producto.getStock() == 0) {
                agotados = agotados + 1;
            }
        }

        return new ResumenInventario(productos, unidades, valorInventario, agotados);
    }
}

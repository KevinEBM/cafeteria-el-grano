package co.cue.cafeteria.venta;

/** Cuántas unidades y cuánto dinero sumaron las ventas de un producto. En JPQL, sum(...) de enteros es Long. */
public record TotalPorProducto(String producto, long unidades, long total) {
}

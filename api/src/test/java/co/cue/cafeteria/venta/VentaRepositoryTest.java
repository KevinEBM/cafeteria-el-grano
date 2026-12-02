package co.cue.cafeteria.venta;

import static org.assertj.core.api.Assertions.assertThat;

import co.cue.cafeteria.producto.Categoria;
import co.cue.cafeteria.producto.Producto;
import co.cue.cafeteria.producto.ProductoRepository;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

/** Prueba de la consulta con group by: repositorios de verdad contra H2 en memoria. */
@DataJpaTest
class VentaRepositoryTest {

    @Autowired
    private ProductoRepository productos;

    @Autowired
    private VentaRepository ventas;

    @Test
    void sumaLasVentasDeCadaProductoYOrdenaDelQueMasVendio() {
        Producto capuchino = productos.save(new Producto("Capuchino", Categoria.BEBIDA, 5500, 40));
        Producto pandebono = productos.save(new Producto("Pandebono", Categoria.PANADERIA, 2500, 30));
        ventas.save(new Venta(capuchino, 3, 16500));
        ventas.save(new Venta(capuchino, 2, 11000));
        ventas.save(new Venta(pandebono, 12, 27000));

        List<TotalPorProducto> totales = ventas.totalesPorProducto();

        assertThat(totales).containsExactly(
                new TotalPorProducto("Capuchino", 5, 27500),
                new TotalPorProducto("Pandebono", 12, 27000));
    }
}

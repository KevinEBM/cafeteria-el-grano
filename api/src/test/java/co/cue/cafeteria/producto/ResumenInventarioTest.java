package co.cue.cafeteria.producto;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

/** Pruebas unitarias del resumen: sin Spring, solo una lista de productos. */
class ResumenInventarioTest {

    @Test
    void conElMenuInicialCalculaLosCuatroValores() {
        List<Producto> menu = List.of(
                new Producto("Café americano", Categoria.BEBIDA, 3500, 50),
                new Producto("Capuchino", Categoria.BEBIDA, 5500, 40),
                new Producto("Jugo de mora", Categoria.BEBIDA, 6000, 20),
                new Producto("Pandebono", Categoria.PANADERIA, 2500, 30),
                new Producto("Croissant", Categoria.PANADERIA, 4500, 15),
                new Producto("Torta de zanahoria", Categoria.POSTRE, 7000, 4));

        ResumenInventario resumen = ResumenInventario.de(menu);

        assertThat(resumen).isEqualTo(new ResumenInventario(6, 159, 685500, 0));
    }

    @Test
    void conUnaListaVaciaTodoEsCero() {
        ResumenInventario resumen = ResumenInventario.de(List.of());

        assertThat(resumen).isEqualTo(new ResumenInventario(0, 0, 0, 0));
    }

    @Test
    void elValorDelInventarioNoSeDesborda() {
        Producto caro = new Producto("Torta de bodas", Categoria.POSTRE, 2_000_000_000, 2);

        ResumenInventario resumen = ResumenInventario.de(List.of(caro));

        assertThat(resumen.valorInventario()).isEqualTo(4_000_000_000L);
    }

    @Test
    void cuentaLosProductosAgotados() {
        List<Producto> lista = List.of(
                new Producto("Capuchino", Categoria.BEBIDA, 5500, 0),
                new Producto("Croissant", Categoria.PANADERIA, 4500, 3));

        ResumenInventario resumen = ResumenInventario.de(lista);

        assertThat(resumen.agotados()).isEqualTo(1);
    }
}

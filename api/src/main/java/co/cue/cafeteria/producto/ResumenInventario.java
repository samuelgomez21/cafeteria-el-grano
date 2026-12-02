package co.cue.cafeteria.producto;

import java.util.List;

/** Estado del inventario de un vistazo. valorInventario es long para que la suma no se desborde. */
public record ResumenInventario(int productos, int unidades, long valorInventario, int agotados) {

    public static ResumenInventario de(List<Producto> lista) {
        int unidades = 0;
        long valor = 0;
        int agotados = 0;
        for (Producto p : lista) {
            unidades += p.getStock();
            valor += (long) p.getPrecio() * p.getStock();
            if (!p.isDisponible()) {
                agotados++;
            }
        }
        return new ResumenInventario(lista.size(), unidades, valor, agotados);
    }
}

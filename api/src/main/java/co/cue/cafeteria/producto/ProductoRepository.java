package co.cue.cafeteria.producto;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProductoRepository extends JpaRepository<Producto, Long> {

    /** Consulta derivada: Spring Data la arma a partir del nombre del método. */
    List<Producto> findByCategoriaOrderByNombre(Categoria categoria);

    /** Productos con el precio entre min y max (ambos incluidos), del más barato al más caro. */
    List<Producto> findByPrecioBetweenOrderByPrecio(int min, int max);

    boolean existsByNombreIgnoreCase(String nombre);

    /** Consulta escrita a mano en JPQL: se habla de clases y atributos, no de tablas. */
    @Query("select p from Producto p where p.stock <= :minimo order by p.stock, p.nombre")
    List<Producto> conStockBajo(@Param("minimo") int minimo);
}

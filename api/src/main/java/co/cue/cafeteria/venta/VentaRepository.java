package co.cue.cafeteria.venta;

import java.util.List;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VentaRepository extends JpaRepository<Venta, Long> {

    boolean existsByProductoId(Long productoId);

    /** @EntityGraph trae el producto en la misma consulta (JOIN) y evita el problema N+1. */
    @EntityGraph(attributePaths = "producto")
    List<Venta> findAllByOrderByIdDesc();
}

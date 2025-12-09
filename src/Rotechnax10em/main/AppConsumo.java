package rotechnax10em.main;

import rotechnax10em.dao.ConsumoDAO;
import rotechnax10em.model.Consumo;

public class AppConsumo {

    public static void main(String[] args) {

        ConsumoDAO dao = new ConsumoDAO();

        // Insertar
        Consumo nuevo = new Consumo(0, "Vaca 12", "Disp A", 15.3, "2025-01-17");
        dao.insertar(nuevo);

        // Consultar
        dao.consultarTodos().forEach(c -> 
            System.out.println(c.getId() + " - " + c.getAnimal() + " - " + c.getCantidad())
        );

        // Actualizar
        Consumo actualizar = new Consumo(1, "Vaca 15", "Disp B", 12.0, "2025-01-18");
        dao.actualizar(actualizar);

        // Eliminar
        dao.eliminar(2);
    }
}
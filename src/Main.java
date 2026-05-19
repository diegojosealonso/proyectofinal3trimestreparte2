import dao.DesarrolladorDAO;
import dao.ProyectoDAO;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import modelo.Desarrollador;
import modelo.Proyecto;

import java.util.List;
import java.util.Map;
public class Main {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("objetodb.odb");
        DesarrolladorDAO desarrolladorDAO = new DesarrolladorDAO(emf);
        ProyectoDAO proyectoDAO = new ProyectoDAO(emf);

        Desarrollador desarrollador = new Desarrollador("Brandon", 1, 1500.0);
        desarrolladorDAO.insertarDesarrollador(desarrollador);
        desarrolladorDAO.actualizarDesarrollador(desarrollador.getId(), "Brandon David", 2, 17500.0);
        desarrolladorDAO.borrarDesarrollador(desarrollador.getId());

        desarrolladorDAO.asignarDesarrolladorAProyecto(1, 1);
        desarrolladorDAO.eliminarAsignacionDeDesarrollador(1, 1);

        List<Proyecto> proyectosDelDesarrollador = desarrolladorDAO.getProyectosSegunDesarrollador(1);
        for (Proyecto p : proyectosDelDesarrollador) {
            System.out.println(p.getNombre());
        }

        double media = desarrolladorDAO.getMediaAnyosExperienciaDesarrolladores();
        System.out.println(media);

        List<Desarrollador> sinProyecto = desarrolladorDAO.getDesarrolladoresSinProyectoAsignado();
        for (Desarrollador d : sinProyecto) {
            System.out.println(d.getNombre());
        }

        Proyecto proyecto = new Proyecto("Proyecto Terry", 10000.0, "Java");
        proyectoDAO.insertarProyecto(proyecto);
        proyectoDAO.actualizarProyecto(proyecto.getId(), "Proyecto Terry 2.0", 15000.0, "Javascript");
        proyectoDAO.borrarProyecto(proyecto.getId());

        List<Desarrollador> desarrolladoresDelProyecto = proyectoDAO.getDesarrolladoresSegunProyecto(1);
        for (Desarrollador d : desarrolladoresDelProyecto) {
            System.out.println(d.getNombre());
        }

        Map<String, Integer> numeroPorProyecto = proyectoDAO.getNumeroDesarrolladoresPorProyecto();
        for (Map.Entry<String, Integer> entry : numeroPorProyecto.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        List<Proyecto> proyectosMasDe5 = proyectoDAO.getProyectosConMasDe5Desarrolladores();
        for (Proyecto p : proyectosMasDe5) {
            System.out.println(p.getNombre());
        }

        List<Proyecto> top3 = proyectoDAO.obtener3ProyectosPresupuestoMasAlto();
        for (Proyecto p : top3) {
            System.out.println(p.getNombre() + ": " + p.getPresupuesto());
        }

        Proyecto masBarato = proyectoDAO.obtenerProyectoMasBaratoPorLenguaje("Java");
        System.out.println(masBarato.getNombre() + ": " + masBarato.getPresupuesto());

        emf.close();
    }
}
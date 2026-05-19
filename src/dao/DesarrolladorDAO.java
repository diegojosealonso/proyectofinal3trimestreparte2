package dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.TypedQuery;
import modelo.Desarrollador;
import modelo.Proyecto;

import java.util.ArrayList;
import java.util.List;

public class DesarrolladorDAO {

    private EntityManagerFactory emf;
    public DesarrolladorDAO(EntityManagerFactory emf) {
        this.emf = emf;
    }

    public void insertarDesarrollador(Desarrollador d) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.persist(d);
        em.getTransaction().commit();
        em.close();
    }

    public void actualizarDesarrollador(int id, String nuevoNombre, Integer nuevosAnyosExperiencia, Double nuevoSalario) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        Desarrollador desarrollador = em.find(Desarrollador.class, id);
        if (desarrollador != null) {
            if (nuevoNombre != null) {
                desarrollador.setNombre(nuevoNombre);
            }
            if (nuevosAnyosExperiencia != null) {
                desarrollador.setAnyosExperiencia(nuevosAnyosExperiencia);
            }
            if (nuevoSalario != null) {
                desarrollador.setSalario(nuevoSalario);
            }
        }
        em.getTransaction().commit();
        em.close();
    }

    public void borrarDesarrollador(int id) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        Desarrollador desarrollador = em.find(Desarrollador.class, id);
        if (desarrollador != null) {
            em.remove(desarrollador);
        }
        em.getTransaction().commit();
        em.close();
    }

    public void asignarDesarrolladorAProyecto(int idDesarrollador, int idProyecto) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        Desarrollador desarrollador = em.find(Desarrollador.class, idDesarrollador);
        Proyecto proyecto = em.find(Proyecto.class, idProyecto);
        if (desarrollador != null && proyecto != null) {
            desarrollador.getProyectos().add(proyecto);
            proyecto.getDesarrolladores().add(desarrollador);
        }
        em.getTransaction().commit();
        em.close();
    }

    public void eliminarAsignacionDeDesarrollador(int idDesarrollador, int idProyecto) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        Desarrollador desarrollador = em.find(Desarrollador.class, idDesarrollador);
        Proyecto proyecto = em.find(Proyecto.class, idProyecto);
        if (desarrollador != null && proyecto != null) {
            desarrollador.getProyectos().remove(proyecto);
            proyecto.getDesarrolladores().remove(desarrollador);
        }
        em.getTransaction().commit();
        em.close();
    }

    public List<Proyecto> getProyectosSegunDesarrollador(int idDesarrollador) {
        EntityManager em = emf.createEntityManager();
        Desarrollador desarrollador = em.find(Desarrollador.class, idDesarrollador);
        List<Proyecto> proyectos = new ArrayList<>();
        if (desarrollador != null) {
            proyectos = desarrollador.getProyectos();
        }
        em.close();
        return proyectos;
    }

    public double getMediaAnyosExperienciaDesarrolladores() {
        EntityManager em = emf.createEntityManager();
        TypedQuery<Double> query = em.createQuery("select avg(d.anyosExperiencia) from Desarrollador d", Double.class);
        double media = query.getSingleResult();
        em.close();
        return media;
    }

    public List<Desarrollador> getDesarrolladoresSinProyectoAsignado() {
        EntityManager em = emf.createEntityManager();
        TypedQuery<Desarrollador> query = em.createQuery("select d from Desarrollador d where size(d.proyectos) = 0", Desarrollador.class);
        List<Desarrollador> desarrolladores = query.getResultList();
        em.close();
        return desarrolladores;
    }
}

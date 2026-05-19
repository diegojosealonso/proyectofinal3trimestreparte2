package dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.TypedQuery;
import modelo.Desarrollador;
import modelo.Proyecto;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ProyectoDAO {
    private EntityManagerFactory emf;
    public ProyectoDAO(EntityManagerFactory emf) {
        this.emf = emf;
    }

    public void insertarProyecto (Proyecto p) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.persist(p);
        em.getTransaction().commit();
        em.close();
    }

    public void actualizarProyecto(int id, String nombre, double presupuesto, String lenguajePrincipal) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        Proyecto proyecto = em.find(Proyecto.class, id);
        if (proyecto != null) {
            if (nombre != null) {
                proyecto.setNombre(nombre);
            }
            if (presupuesto != 0) {
                proyecto.setPresupuesto(presupuesto);
            }
            if (lenguajePrincipal != null) {
                proyecto.setLenguajePrincipal(lenguajePrincipal);
            }
        }
        em.getTransaction().commit();
        em.close();
    }

    public void borrarProyecto (int id) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        Proyecto p = em.find(Proyecto.class, id);
        if (p != null) {
            em.remove(p);
        }
        em.getTransaction().commit();
        em.close();
    }

    public Map<String, Integer> getNumeroDesarrolladoresPorProyecto() {
        EntityManager em = emf.createEntityManager();
        List<Proyecto> proyectos = em.createQuery("SELECT p FROM Proyecto p", Proyecto.class).getResultList();
        Map<String, Integer> desarrolladores = new HashMap<>();
        for (Proyecto p : proyectos) {
            desarrolladores.put(p.getNombre(), p.getDesarrolladores().size());
        }
        em.close();
        return desarrolladores;
    }

    public List<Desarrollador> getDesarrolladoresSegunProyecto(int idProyecto) {
        EntityManager em = emf.createEntityManager();
        Proyecto proyecto = em.find(Proyecto.class, idProyecto);
        List<Desarrollador> desarrolladores = new ArrayList<>();
        if (proyecto != null) {
            desarrolladores = proyecto.getDesarrolladores();
        }
        em.close();
        return desarrolladores;
    }

    public List<Proyecto> getProyectosConMasDe5Desarrolladores() {
        EntityManager em = emf.createEntityManager();
        List<Proyecto> todos = em.createQuery("select p from Proyecto p", Proyecto.class).getResultList();
        List<Proyecto> proyectos = new ArrayList<>();
        for (Proyecto p : todos) {
            if (p.getDesarrolladores().size() > 5) {
                proyectos.add(p);
            }
        }
        em.close();
        return proyectos;
    }

    public List<Proyecto> obtener3ProyectosPresupuestoMasAlto() {
        EntityManager em = emf.createEntityManager();
        TypedQuery<Proyecto> query = em.createQuery("select p from Proyecto p order by p.presupuesto desc", Proyecto.class);
        query.setMaxResults(3);
        List<Proyecto> proyectos = query.getResultList();
        em.close();
        return proyectos;
    }

    public Proyecto obtenerProyectoMasBaratoPorLenguaje(String lenguaje) {
        EntityManager em = emf.createEntityManager();
        TypedQuery<Proyecto> query = em.createQuery("select p from Proyecto p where p.lenguajePrincipal = :lenguaje order by p.presupuesto asc", Proyecto.class);
        query.setParameter("lenguaje", lenguaje);
        query.setMaxResults(1);
        Proyecto proyecto = query.getSingleResult();
        em.close();
        return proyecto;
    }
}

package dao;

import Modelo.Empleado;
import jakarta.persistence.*;

import java.util.List;

public class EmpleadoDAO {
    private EntityManager em;

    public EmpleadoDAO(EntityManager em) {
        this.em = em;
    }

    public Empleado buscarId(Long id) {
        return em.find(Empleado.class, id);
    }


    public void Actualizar(Empleado e) {
        em.getTransaction().begin();
        em.merge(e);
        em.getTransaction().commit();
    }

    public void eliminar(Long id) {
        Empleado e = em.find(Empleado.class, id);
        if (e != null) {
            em.getTransaction().begin();
            em.remove(e);
            em.getTransaction().commit();
        }
    }


    public void guardar(Empleado e) {
        em.getTransaction().begin();
        em.persist(e);
        em.getTransaction().commit();
    }

    public List<Empleado> listar() {
        return em.createQuery("SELECT e FROM Empleado e", Empleado.class).getResultList();
    }
}
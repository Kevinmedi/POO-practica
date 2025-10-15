package dao;

import Modelo.Cargo;
import jakarta.persistence.*;

import java.util.List;

public class CargoDAO {
    private EntityManager em;

    public CargoDAO(EntityManager em) {
        this.em = em;
    }

    public void guardar(Cargo cargo) {
        em.getTransaction().begin();
        em.persist(cargo);
        em.getTransaction().commit();
    }

    public void Actualizar(Cargo cargo) {
        em.getTransaction().begin();
        em.merge(cargo);
        em.getTransaction().commit();
    }

    public Cargo buscarId(Long id) {
        return em.find(Cargo.class, id);
    }

    public List<Cargo> listar() {
        return em.createQuery("SELECT c FROM Cargo c", Cargo.class).getResultList();
    }

    public void eliminar(Long id) {
        Cargo cargo = em.find(Cargo.class, id);
        if (cargo != null) {
            em.getTransaction().begin();
            em.remove(cargo);
            em.getTransaction().commit();
        }

    }
}
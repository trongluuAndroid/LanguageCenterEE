/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mypack.sessionbean;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;
import mypack.entity.Material;

/**
 *
 * @author Windows
 */
@Stateless
public class MaterialFacade extends AbstractFacade<Material> implements MaterialFacadeLocal {

    @PersistenceContext(unitName = "thuctap2025-ejbPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public MaterialFacade() {
        super(Material.class);
    }
    @Override
    public List<Material> findByClassId(int classId) {
    return em.createQuery("SELECT m FROM Material m WHERE m.classID.classID = :classId", Material.class)
             .setParameter("classId", classId)
             .getResultList();
}
    
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mypack.sessionbean;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import mypack.entity.Role;

/**
 *
 * @author Windows
 */
@Stateless
public class RoleFacade extends AbstractFacade<Role> implements RoleFacadeLocal {

    @PersistenceContext(unitName = "thuctap2025-ejbPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public RoleFacade() {
        super(Role.class);
    }
    @Override
    public Role findByName(String roleName) {
        if (roleName == null || roleName.trim().isEmpty()) {
            return null;
        }

        try {
            TypedQuery<Role> query = em.createNamedQuery("Role.findByRoleName", Role.class);
            query.setParameter("roleName", roleName.trim());
            return query.getSingleResult();
        } catch (NoResultException e) {
            return null; // Không tìm thấy
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
}

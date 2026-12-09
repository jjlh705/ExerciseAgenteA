/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.sena.exerciseagentea.persistence;

import co.edu.sena.exerciseagentea.model.User;
import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.Query;

/**
 * Fecha: 09 / 12 / 2026
 * @author Juan José Lozano Holguín
 * Objetivo: fachada modelo usuario
 */
public class UserFacade extends AbstractFacade<User>{
    
    public UserFacade() {
        super(User.class);
    }
    
    /**
     * consultar usuario por documento y contraseña
     * @param document
     * @param password
     * @return 
     */
    public User login(long document, String password)
    {
        try {
            EntityManager em = JPAUtil.getEntityManager();
            Query query = em.createQuery("select u from User u where u.document = :document and u.password = :password")
                    .setParameter("document", document)
                    .setParameter("password", password);
            return (User) query.getSingleResult();
        } catch (NoResultException e){
            return null;
        }
    }
}

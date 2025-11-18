package org.ma.projet.service;

import jakarta.transaction.Transactional;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.ma.projet.classes.commande;
import org.ma.projet.dao.IDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Transactional
public class CommandeService implements IDao<commande> {

    @Autowired
    private SessionFactory sessionFactory;

    @Override
    public boolean create(commande commande) {
        Session session = sessionFactory.openSession();
        session.save(commande);
        return true;
    }

    @Override
    public boolean update(commande commande) {
        sessionFactory.getCurrentSession().update(commande);
        return true;
    }

    @Override
    public boolean delete(commande commande) {
        sessionFactory.getCurrentSession().delete(commande);
        return true;
    }

    @Override
    public commande findById(long id) {
        return sessionFactory.getCurrentSession().get(commande.class, id);
    }

    @Override
    public List<commande> findAll() {
        return sessionFactory.getCurrentSession()
                .createQuery("from commande").list();
    }
}
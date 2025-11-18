package org.ma.projet.service;

import org.ma.projet.classes.lignecommandeproduit;
import org.ma.projet.dao.IDao;
import jakarta.transaction.Transactional;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Transactional
public class LigneCommandeService implements IDao<lignecommandeproduit> {

    @Autowired
    private SessionFactory sessionFactory;

    @Override
    public boolean create(lignecommandeproduit LigneCommandeProduit) {
        Session session = sessionFactory.openSession();
        session.save(LigneCommandeProduit);
        return true;
    }

    @Override
    public boolean update(lignecommandeproduit LigneCommandeProduit) {
        sessionFactory.getCurrentSession().update(LigneCommandeProduit);
        return true;
    }

    @Override
    public boolean delete(lignecommandeproduit LigneCommandeProduit) {
        sessionFactory.getCurrentSession().delete(LigneCommandeProduit);
        return true;
    }

    @Override
    public lignecommandeproduit findById(long id) {
        return sessionFactory.getCurrentSession().get(lignecommandeproduit.class, id);
    }

    @Override
    public List<lignecommandeproduit> findAll() {
        return sessionFactory.getCurrentSession()
                .createQuery("from lignecommandeproduit").list();
    }
}
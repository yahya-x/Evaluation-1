package org.ma.projet.service;

  import  org.ma.projet.*;
  import jakarta.transaction.Transactional;
  import org.hibernate.Session;
  import org.hibernate.SessionFactory;
  import org.ma.projet.classes.*;
  import org.ma.projet.dao.IDao;
  import org.springframework.beans.factory.annotation.Autowired;
  import org.springframework.stereotype.Repository;

  import java.util.List;

@Repository
@Transactional
public class CategorieService implements IDao<categorie> {

    @Autowired
    private SessionFactory sessionFactory;

    @Override
    @Transactional
    public boolean create(categorie categorie) {
        Session session = sessionFactory.openSession();
        session.save(categorie);
        return true;
    }

    @Override
    public boolean update(categorie categorie) {
        sessionFactory.getCurrentSession().update(categorie);
        return true;
    }

    @Override
    public boolean delete(categorie categorie) {
        sessionFactory.getCurrentSession().delete(categorie);
        return true;
    }

    @Override
    public categorie findById(long id) {
        return sessionFactory.getCurrentSession().get(categorie.class, id);
    }

    @Override
    public List<categorie> findAll() {
        return sessionFactory.getCurrentSession()
                .createQuery("from categorie").list();
    }
}
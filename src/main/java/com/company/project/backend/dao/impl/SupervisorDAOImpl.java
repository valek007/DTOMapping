package com.company.project.backend.dao.impl;

import com.company.project.backend.dao.SupervisorDAO;
import com.company.project.backend.entity.Supervisor;
import com.company.project.backend.config.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class SupervisorDAOImpl implements SupervisorDAO {

    @Override
    public Supervisor findById(Long id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Supervisor supervisor = session.get(Supervisor.class, id);
        session.close();
        return supervisor;
    }

    @Override
    public List<Supervisor> findAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Supervisor> list = session.createQuery("FROM Supervisor", Supervisor.class).list();
        session.close();
        return list;
    }

    @Override
    public void save(Supervisor supervisor) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.persist(supervisor);
        tx.commit();
        session.close();
    }

    @Override
    public void update(Supervisor supervisor) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.merge(supervisor);
        tx.commit();
        session.close();
    }

    @Override
    public void delete(Supervisor supervisor) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.remove(supervisor);
        tx.commit();
        session.close();
    }
}

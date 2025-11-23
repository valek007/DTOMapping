package com.company.project.backend.config;

import com.company.project.backend.entity.NameTitle;
import com.company.project.backend.entity.Supervisor;
import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {

    private static final SessionFactory sessionFactory = buildSessionFactory();

    private static SessionFactory buildSessionFactory() {
        try {
            // CARGA SOLO HIBERNATE.PROPERTIES
            Configuration configuration = new Configuration();

            configuration.addAnnotatedClass(Supervisor.class);
            configuration.addAnnotatedClass(NameTitle.class);

            return configuration
                    .buildSessionFactory(
                            new StandardServiceRegistryBuilder()
                                    .applySettings(configuration.getProperties())
                                    .build()
                    );

        } catch (Throwable ex) {
            System.err.println("Initial SessionFactory creation failed." + ex);
            throw new ExceptionInInitializerError(ex);
        }
    }

    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }
}

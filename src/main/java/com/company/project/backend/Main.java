package com.company.project.backend;

import com.company.project.backend.config.HibernateUtil;
import com.company.project.backend.entity.NameTitle;
import com.company.project.backend.entity.Supervisor;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;

import java.util.List;


public class Main {
    public static void main(String[] args) {

        // Initialize Hibernate
        SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
        System.out.println("Hibernate SessionFactory initialized: " + (sessionFactory != null));

        /*// Create DAO
        SupervisorDAO supervisorDAO = new SupervisorDAOImpl();

        // Create Service
        SupervisorService supervisorService = new SupervisorServiceImpl(supervisorDAO);

        // Create DTO
        SupervisorDTO newSupervisor = SupervisorDTO.builder()
                .name("Test User")
                .title("Demo Supervisor")
                .salary(75000.00)
                .hire_date(new Date())
                .subordinantes(3)
                .build();

        // Save supervisor
        supervisorService.save(newSupervisor);
        System.out.println("Supervisor saved!");

        // List all supervisors
        System.out.println("Listing supervisors:");
        supervisorService.findAll().forEach(s ->
                System.out.println(s.getId() + " | " + s.getName() + " | " + s.getTitle())
        );

        // Close Hibernate
        sessionFactory.close();
        System.out.println("SessionFactory closed.");*/

        Session session = sessionFactory.openSession();

        try (session) {
            session.beginTransaction();

            /*
             * ===============================================================
             * 1. DTO Projection (Constructor Expression)
             * ---------------------------------------------------------------
             * Uses HQL to directly instantiate a DTO class using its constructor.
             * Requires a matching constructor in NameTitle(Long id, String name).
             * This is type-safe and commonly used in HQL-based DTO queries.
             * ===============================================================
             */
    /*
    Query<NameTitle> query = session.createQuery(
            "select new NameTitle(sup.id, sup.name) from Supervisor sup",
            NameTitle.class
    );
    List<NameTitle> results = query.getResultList();
    results.forEach(System.out::println);
    */


            /*
             * ===============================================================
             * 2. Scalar Projection (Object[] Mapping)
             * ---------------------------------------------------------------
             * HQL returning scalar values instead of entities/DTOs.
             * Each row is returned as an Object[].
             * Useful for quick testing but not very readable or type-safe.
             * ===============================================================
             */
    /*
    Query<Object[]> query = session.createQuery(
            "select sup.id, sup.name from Supervisor sup"
    );
    query.getResultList().forEach(obj -> System.out.println(Arrays.toString(obj)));
    */


            /*
             * ===============================================================
             * 3. Native SQL Projection (Basic)
             * ---------------------------------------------------------------
             * Executes a raw SQL query and maps columns to a DTO class.
             * Requires column names to match DTO property names.
             * More flexible but less portable since SQL is vendor-specific.
             * ===============================================================
             */
    /*
    NativeQuery<NameTitle> nativeQuery = session.createNativeQuery(
            "select sup.id, sup.name from m4l16.company.supervisors sup",
            NameTitle.class
    );
    List<NameTitle> results = nativeQuery.getResultList();
    results.forEach(System.out::println);
    */


            /*
             * ===============================================================
             * 4. Native SQL Projection with @SqlResultSetMapping
             * ---------------------------------------------------------------
             * Uses a predefined SQL result mapping (NameTitleMapping)
             * declared in the entity using @SqlResultSetMapping.
             * Allows full control over column-to-field mapping.
             * ===============================================================
             */
    /*
    NativeQuery<NameTitle> nativeQuery2 = session.createNativeQuery(
            "select sup.id, sup.name from m4l16.company.supervisors sup",
            "NameTitleMapping"
    );
    List<NameTitle> list2 = nativeQuery2.list();
    System.out.println(list2);
    */


            /*
             * ===============================================================
             * 5. Native SQL Projection with aliasToBean (Legacy)
             * ---------------------------------------------------------------
             * Uses a legacy Hibernate ResultTransformer.
             * It maps SQL result aliases to JavaBean properties via setters.
             * Deprecated in Hibernate 5/6 — kept here for historical reference.
             * ===============================================================
             */
    /*
    NativeQuery nativeQuery3 = session.createNativeQuery(
            "select sup.id as id, sup.name as name from m4l16.company.supervisors sup"
    );
    List<NameTitle> list3 = nativeQuery3
            .setResultTransformer(Transformers.aliasToBean(NameTitle.class))
            .list();

    System.out.println(list3);
    */


            /*
             * ===============================================================
             * 6. Criteria API (Modern JPA Criteria Query)
             * ---------------------------------------------------------------
             * Type-safe, programmatic query building.
             * Recommended for dynamic queries and enterprise applications.
             * ===============================================================
             */
            CriteriaBuilder cb = session.getCriteriaBuilder();
            CriteriaQuery<NameTitle> cq = cb.createQuery(NameTitle.class);

            // Define FROM clause (root entity)
            Root<Supervisor> root = cq.from(Supervisor.class);

            // Define SELECT clause (projection)
            cq.multiselect(
                    root.get("id").alias("id"),
                    root.get("name").alias("name")
            );

            Query<NameTitle> criteriaQuery = session.createQuery(cq);
            List<NameTitle> criteriaResults = criteriaQuery.getResultList();

            System.out.println(criteriaResults);

            // Commit transaction if needed
            session.getTransaction().commit();

        } catch (Exception e) {
        }
    }
}

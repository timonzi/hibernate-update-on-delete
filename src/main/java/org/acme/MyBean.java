package org.acme;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import org.acme.entities.EntityA;
import org.acme.entities.EntityB;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@ApplicationScoped
public class MyBean {

    private final Logger logger = LoggerFactory.getLogger(getClass());
    private final EntityManager entityManager;


    @Inject
    public MyBean(
            final EntityManager entityManager
    ) {
        this.entityManager = entityManager;
    }


    @Transactional
    void createEntities() {
        logger.info("#######################################################");
        logger.info("################### create entities ###################");
        logger.info("#######################################################");

        final var a = new EntityA();
        a.setId("a1");

        final var b = new EntityB();
        b.setId("b1");

        a.getBs().add(b);
        b.setA(a);

        entityManager.persist(a);
        entityManager.persist(b);
    }


    @Transactional
    void deleteEntityB() {
        logger.info("#######################################################");
        logger.info("#################### delete entity ####################");
        logger.info("#######################################################");


        final var b = loadEntity(EntityB.class, "b1");
        final var a = b.getA();

        a.getBs().remove(b);
        b.setA(null);

        // When executing the flush, we get the new/correct values (removed reference)
//        entityManager.flush();

        entityManager.remove(b);
    }


    public <T> T loadEntity(
            Class<T> entityClass,
            String primaryKey
    ) {
        return entityManager.find(entityClass, primaryKey);
    }

}

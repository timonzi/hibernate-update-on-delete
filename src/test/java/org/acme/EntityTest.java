package org.acme;

import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Test;

@QuarkusTest
class EntityTest {

    @Inject
    MyBean myBean;

    @Test
    @SuppressWarnings("java:S2699")
    void testEntities() {
        myBean.createEntities();
        myBean.deleteEntityB();
    }

}
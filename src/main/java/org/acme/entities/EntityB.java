package org.acme.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class EntityB {
    @Id
    private String id;

    @ManyToOne
    @JoinColumn(name = "a_id")
    private EntityA a;

    public String getId() {
        return id;
    }

    public void setId(final String id) {
        this.id = id;
    }

    public EntityA getA() {
        return a;
    }

    public void setA(final EntityA a) {
        this.a = a;
    }
}

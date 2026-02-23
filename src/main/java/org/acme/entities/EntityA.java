package org.acme.entities;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

import java.util.ArrayList;
import java.util.List;

@Entity
public class EntityA {
    @Id
    private String id;

    @OneToMany(mappedBy = "a", cascade = CascadeType.ALL)
    private List<EntityB> bs = new ArrayList<>();

    public String getId() {
        return id;
    }

    public void setId(final String id) {
        this.id = id;
    }

    public List<EntityB> getBs() {
        return bs;
    }

    public void setBs(final List<EntityB> bs) {
        this.bs = bs;
    }
}

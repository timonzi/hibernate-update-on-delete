# hibernate-update-on-delete

This project is for reproduction of a problem regarding an (unnecessary) update statement when deleting an entity record.

## Scenario

We have the following entities:

- Entity A
- Entity B

Those have a bidirectional relationship (one-to-many).

When deleting a record of Entity B, we remove the relation in beforehand.

Why?: This was necessary in the past. If we didn't remove the relationship, nothing happened.
With the current version of Hibernate, this is no longer necessary, but in some older libraries we still have this code.

## What is the problem?

Execute the test (EntityTest).

Let’s check the log output:

```
[...]
2026-02-23 14:38:50,456 TRACE [org.hib.orm.jdb.bind] (main) binding parameter (1:VARCHAR) <- [a1]
[Hibernate] 
    update
        EntityB 
    set
        a_id=? 
    where
        id=?
2026-02-23 14:38:50,467 TRACE [org.hib.orm.jdb.bind] (main) binding parameter (1:VARCHAR) <- [a1]
2026-02-23 14:38:50,467 TRACE [org.hib.orm.jdb.bind] (main) binding parameter (2:VARCHAR) <- [b1]
[Hibernate] 
    delete 
    from
        EntityB 
    where
        id=?
2026-02-23 14:38:50,471 TRACE [org.hib.orm.jdb.bind] (main) binding parameter (1:VARCHAR) <- [b1]
```

We can see that Hibernate

- executes an UPDATE statement for an entity that is deleted (in the same transaction)
- the UPDATE statement gets the old values (`a_id = a1` instead of `a_id = null`)

### Why is this a problem?

We track changes in our database via triggers on the tables.
We now get an unnecessary update entry, <u>which additionally has the wrong/old values</u>.

## Expectation

- Updates should not be executed/triggered when deleting the entity.
- If there is an UPDATE statement, it should contain the new values.
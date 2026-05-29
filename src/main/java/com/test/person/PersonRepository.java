package com.test.person;

import org.spring.annotation.Repository;
import org.spring.hibernate.repository.BaseRepository;
import org.spring.hibernate.session.Session;

@Repository
public class PersonRepository extends BaseRepository<Person, Long> {
    protected PersonRepository(Class<Person> entityClass, Session session) {
        super(entityClass, session);
    }
}

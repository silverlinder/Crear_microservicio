package com.empresa.customer.adapters.out.persistence;

import com.empresa.customer.adapters.out.persistence.entity.CustomerEntity;
import com.empresa.customer.model.CustomerModel;
import com.empresa.customer.ports.out.CustomerRepositoryPort;
import com.empresa.customer.valueObjetcs.CustomerEmail;
import com.empresa.customer.valueObjetcs.CustomerId;
import com.empresa.customer.valueObjetcs.CustomerName;

import javax.enterprise.context.ApplicationScoped;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.transaction.Transactional;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class CustomerRepositoryJPA implements CustomerRepositoryPort {

    @PersistenceContext(unitName = "notifierJpa") // debe coincidir con persistence.xml
    private EntityManager em; //obj de interface

    @Override
    @Transactional
    public CustomerModel save(CustomerModel customer) {
        if (customer == null) return null;
        //convertimos domain-> entity
        CustomerEntity entity = toEntity(customer);

        // INSERT
        if (entity.getId() == null) {
            em.persist(entity);//save en DB
            em.flush(); // sincroniza BD con id generado
            return toModel(entity);
        }

        // UPDATE
        CustomerEntity managed = em.merge(entity);
                return toModel(managed);
    }

    @Override
    public Optional<CustomerModel> getById(CustomerId id) {
        if (id == null) return Optional.empty();

        CustomerEntity entity = em.find(CustomerEntity.class, id.value());
        return Optional.ofNullable(entity).map(this::toModel);
    }

    @Override
    public Optional<CustomerModel> getByEmail(CustomerEmail email) {
        if (email == null) return Optional.empty();

        List<CustomerEntity> result = em.createQuery(
                        "SELECT c FROM CustomerEntity c WHERE c.email = :email",
                        CustomerEntity.class)
                .setParameter("email", email.value())
                .setMaxResults(1)
                .getResultList();

        return result.isEmpty()
                ? Optional.empty()
                : Optional.of(toModel(result.get(0)));
    }

    @Override
    public List<CustomerModel> getAll() {
        return em.createQuery(
                        "SELECT c FROM CustomerEntity c ORDER BY c.id",
                        CustomerEntity.class)
                .getResultList()
                .stream()
                .map(this::toModel)
                .toList();
    }

    @Override
    @Transactional
    public boolean delete(CustomerId id) {
        if (id == null) return false;

        CustomerEntity entity = em.find(CustomerEntity.class, id.value());
        if (entity == null) return false;

        em.remove(entity);
        return true;
    }

    // ----------------------------
    // Mappers Entity -> Domain
    // ----------------------------
    private CustomerEntity toEntity(CustomerModel model) {
        CustomerEntity e = new CustomerEntity();
        e.setId(model.getId() != null ? model.getId().value() : null);
        e.setName(model.getName().value());
        e.setEmail(model.getEmail().value());
        e.setCreatedAt(model.getCreatedAt());
        return e;
    }
    // Entity -> Domain
    private CustomerModel toModel(CustomerEntity e) {
        return new CustomerModel(
                new CustomerId(e.getId()),
                new CustomerName(e.getName()),
                new CustomerEmail(e.getEmail()),
                e.getCreatedAt()
        );
    }
}
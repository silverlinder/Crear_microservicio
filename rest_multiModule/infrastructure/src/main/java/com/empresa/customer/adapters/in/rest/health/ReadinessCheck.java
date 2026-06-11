package com.empresa.customer.adapters.in.rest.health;

import com.empresa.customer.adapters.out.persistence.CustomerRepositoryJPA;

import org.eclipse.microprofile.health.HealthCheck;
import org.eclipse.microprofile.health.HealthCheckResponse;
import org.eclipse.microprofile.health.Readiness;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
/*Health check de lectura -> listo*/

@Readiness
@ApplicationScoped
public class ReadinessCheck implements HealthCheck {

    @Inject
    CustomerRepositoryJPA repository;

    @Override
    public HealthCheckResponse call() {
        boolean ready = repository != null;

        return ready
                ? HealthCheckResponse.up("Repository ready")
                : HealthCheckResponse.down("Repository not available");
    }
}

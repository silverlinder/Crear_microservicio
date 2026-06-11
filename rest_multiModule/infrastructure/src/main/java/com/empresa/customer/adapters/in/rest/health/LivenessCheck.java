package com.empresa.customer.adapters.in.rest.health;

import javax.enterprise.context.ApplicationScoped;
import org.eclipse.microprofile.health.HealthCheck;
import org.eclipse.microprofile.health.HealthCheckResponse;
import org.eclipse.microprofile.health.Liveness;
/*Health check
@Liveness comprueba si la app esta corriendo en el microservicio*/

@Liveness  // Health
@ApplicationScoped
public class LivenessCheck implements HealthCheck {

    @Override
    public HealthCheckResponse call() {
        return HealthCheckResponse.up("### Application is running");
    }
}

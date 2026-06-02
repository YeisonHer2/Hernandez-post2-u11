package com.universidad.post1_u11.service;

import com.universidad.post1_u11.model.Pedido;
import org.springframework.stereotype.Component;

public interface EstrategiaEnvio {
    double calcularCosto(Pedido pedido);
}

@Component("ESTANDAR")
class EnvioEstandar implements EstrategiaEnvio {
    @Override
    public double calcularCosto(Pedido pedido) {
        return pedido.getTotal() > 50 ? 0.0 : 5.99;
    }
}

@Component("EXPRESS")
class EnvioExpress implements EstrategiaEnvio {
    @Override
    public double calcularCosto(Pedido pedido) {
        return 12.99;
    }
}

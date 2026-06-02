package com.universidad.post1_u11;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import com.universidad.post1_u11.model.Pedido;
import com.universidad.post1_u11.service.EnvioService;
import java.util.Map;

@SpringBootTest
class Post1U11ApplicationTests {

	 private EnvioService service = new EnvioService(Map.of(
			 "ESTANDAR", pedido -> pedido.getTotal() > 50 ? 0 : 5,
			 "EXPRESS", pedido -> pedido.getTotal() > 50 ? 0 : 10
	 ));
	 

	@Test
void calcularEnvio_estandar_conTotalAlto_debeSerGratis() {
 Pedido p = new Pedido(); p.setTotal(60.0);
 assertEquals(0.0, service.calcularEnvio(p, "ESTANDAR"), 0.001);
}
@Test
void aprobarCredito_clienteNulo_debeRechazar() {
 assertEquals("RECHAZADO", service.aprobarCredito(null, 1000));
}

}

Yeison Ivan Hernandez Montoya - 1152165


Métricas Iniciales (SonarQube — Primera Evaluación)
Métrica	Valor inicial
Dashboard	

Complejidad calcularEnvio	12 (Cyclomatic) / 5 (Cognitive)
Complejidad aprobarCredito	6
Code Smells detectados	5
Technical Debt Ratio	≤ 5% (Grado A)
Cobertura de pruebas	0.0%
Refactorizaciones Implementadas
1. Aplicación del Patrón Strategy en calcularEnvio

La lógica de cálculo de envíos estaba concentrada en una estructura switch, lo que aumentaba la complejidad y dificultaba la incorporación de nuevos tipos de envío. Para solucionar este problema, se implementó una interfaz denominada EstrategiaEnvio, acompañada por varias clases concretas encargadas de cada modalidad de envío: estándar, express, mismo día y gratuito.

De esta manera, el servicio principal delega el cálculo a la estrategia correspondiente mediante inyección de dependencias, eliminando la necesidad de mantener múltiples condiciones dentro del método.

2. Uso de Cláusulas de Guarda en aprobarCredito

El método original presentaba varios niveles de anidación que dificultaban la lectura y el mantenimiento del código. Se reorganizó la lógica utilizando cláusulas de guarda, permitiendo validar cada condición de rechazo al inicio del método.

Gracias a esta modificación, el flujo principal del proceso queda más claro y el resultado de aprobación se obtiene únicamente cuando todas las validaciones han sido superadas satisfactoriamente.

Resultados Obtenidos
Método	Complejidad antes	Complejidad después	Mejora
calcularEnvio	5	1	80%
aprobarCredito	6	2	67%
Quality Gate




Reflexión sobre el Patrón Strategy y el Principio Open/Closed

La implementación del patrón Strategy contribuye directamente al cumplimiento del principio Abierto/Cerrado (Open/Closed Principle). Gracias a esta estructura, el servicio de envíos no requiere modificaciones cuando surge un nuevo tipo de envío; basta con crear una nueva estrategia especializada e incorporarla al sistema.

Este enfoque favorece la extensibilidad de la aplicación, reduce el riesgo de introducir errores en funcionalidades existentes y mantiene el código más organizado y fácil de mantener a largo plazo. Además, evita la proliferación de estructuras condicionales complejas que suelen crecer conforme aumentan los requerimientos del negocio.
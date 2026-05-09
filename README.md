# Kafka Ejercicio

Hola, buen dia, me di a la tarea de poder complementar el ejercicio de kafka con algunos de los escenarios que he llegado a realizar.


## LEVANTAR PROYECTO
1. Iniciar Kafka y Zookeeper
```bash
    docker compose up -d
```
2. Iniciar el producer
```bash
    Yo normalmente lo incio desde el IDE, Run Java -> desde la clase ProducerApplication
```
3. Iniciar el consumer
```bash
    Mismo caso para el consumer -> Run Java -> desde la clase ConsumerApplication
```

## ESCENARIOS DE PRUEBA
Para poder probar los 4 escenarios que tiene el proyecto, se puede usar la aplicacion que se encuentra en la carpeta cli-client.

Lo que hace esta aplicación es mandar petciones API REST al puerto 8080 donde se encuentra el producer y este se encarga de mandar los mensajes a los topicos correspondientes.

```bash
    1. Ejemplo 1: Tópico simple-test
    2. Ejemplo 2: Manejo de Errores (Forzar error)
    3. Ejemplo 3: Tópico test-database (WebFlux)
    4. Ejemplo 4: Tópico replica-test
```

Son 4 pruebas muy simples pero que permiten ver como se puede ocupar kafka.
*   El caso 1: Es un mensaje simple que se manda a un topico (Este es el ejercicio que se pidió y `en el documento que comparti por la tarde explico mas a detalle como se generó este proyecto`).
*   El caso 2: Intento simular un error en el producer.
*   El caso 3: Es un escenario donde busco simular algo mas parecido de un proyecto real, donde hay que consultar una BD y luego consumir un servicio externo, en este caso ocupo webflux  ya que un error comun al ocupar kafka es muchos realizan procesos sincronos y esto genera bloqueos.
*   El caso 4: Este también es un escenario común donde buscamos ver que se pueden replicar los mensajes si ocupamos el mismo topico con diferentes group-id.

Hay mas escenarios que se pueden llegar a ocupar pero estos de momento son algunos de los casos mas comunes con los que me he llegado a topar en proyectos anteriores.

## PRUEBAS INTEGRALES
En la clase `PublisherIntegrationTest` dentro del `MS Producer` agregue algunas pruebas con estos escenarios.


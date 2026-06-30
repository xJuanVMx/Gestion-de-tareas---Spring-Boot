# RESPUESTAS

## 11. ¿Cuál es la diferencia entre @RestController y @Controller en Spring Boot?

La diferencia es que @Controller se usa cuando la aplicación devuelve vistas o páginas web, mientras que @RestController se utiliza para crear APIs que responden con datos, normalmente en formato JSON.

---

## 12. ¿Por qué se usan DTOs en lugar de exponer directamente la entidad JPA?

Los DTOs permiten enviar solo la información que necesita el cliente y evitan mostrar todos los datos de la entidad. Además, ayudan a mantener el código más organizado y a proteger información que no debería ser visible.

---

## 13. ¿Qué ventaja tiene @PrePersist sobre asignar la fecha en el constructor de la entidad?

La ventaja de @PrePersist es que la fecha se asigna automáticamente justo antes de guardar el registro en la base de datos. De esta forma se asegura que siempre tenga la fecha correcta, sin importar cómo se cree el objeto.

---

## 14. ¿Qué diferencia hay entre spring.jpa.hibernate.ddl-auto=update y ddl-auto=create? ¿Cuál usarías en producción y por qué?

La opción update conserva los datos y solo actualiza la estructura de la base de datos si es necesario. En cambio, create elimina la tabla y la vuelve a crear cada vez que se inicia la aplicación, por lo que se pierden los datos.

En producción usaría update, porque permite mantener la información de los usuarios y evita que se borren los registros.

---

## 15. Si esta API fuera a producción con usuarios reales, menciona al menos 3 cambios que harías en la configuración o arquitectura.

1. Agregaría autenticación y autorización para que solo los usuarios permitidos puedan acceder a la API.
2. Configuraría un mejor manejo de errores para mostrar mensajes claros sin exponer información del sistema.
3. Usaría una base de datos segura con copias de respaldo para evitar la pérdida de información.
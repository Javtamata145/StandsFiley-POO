# PD7 acompletar ejercicio de la PD6

## Descripción PD7
-Lo que pedía la PD7 era agregar uns lista de los que faltan por terminar sus pagos, con sus pagos correspondientes y otra lista que corresponda a los que ya terminaron sus pagos.

-Lo que se implemento fueron dos sets, para que de esta forma se guarde en el primer set los usuarios y su pago que les hace falta por terminar, en el segundo set se guardan los que ya se completaron. Se implementó con sets para que al momento de imprimirse solo se tenga que usar un for each en cada set al llamarlos y de esta forma se representaría la lista, de igual manera con la facilidad con la que se agregan y remueven elementos en un set. Se tneía que fuera un set de pares pero al no haber pares en java se uso SimpleEntry, de esta forma, los dos valores que se ponen son <Reserva y pago>. De esta forma al ser las reservas únicas no se podrán repetir y sobreescribir un mismo valor. Esto se implementó en el la clase Registropagos en la carpeta de servicios.
Al momento de sacar la lista es solo imprimirla con un for each, es por esta razon que se implementaron con sets las listas.
Se agregó un usaurio al main para el momento de la impresión se pueda ver como se genera la tabla.

-Además se corrigieron unos errores extra del programa, como quitar los imports que no se usaban en la clase ServicioPagos.

# Demás entregas de PD en RAMAS

# Sistema de Gestión de Stands de Feria

## Descripción
Sistema destinado a gestionar la disponibilidad, reservación, pago y transferencia de stands de la feria FILEY, facilitando la administración y el seguimiento de las operaciones realizadas por los usuarios.

## Funcionalidades principales

- **Gestión de stands:** consulta de identificadores, dimensiones, superficie, precio y disponibilidad.
- **Reservaciones:** reserva de stands disponibles mediante un pago inicial del 15%, con un plazo de un mes para completar el pago.
- **Gestión de pagos:** registro y verificación de pagos, aplicación de descuentos por pronto pago y actualización del estado de los stands.
- **Notificaciones:** envío de avisos por correo electrónico y dentro del sistema sobre reservaciones, fechas límite, vencimientos y descuentos.
- **Transferencia de stands:** transferencia de stands bloqueados mediante códigos únicos y validación de permisos.
- **Gestión de usuarios:** registro e inicio de sesión con validación de datos y acceso restringido a los módulos correspondientes.

## Requisitos no funcionales

El sistema contempla aspectos de seguridad, integridad de la información, concurrencia, accesibilidad, facilidad de uso, disponibilidad y rendimiento. También considera la protección de contraseñas y la automatización de tareas relacionadas con las reservaciones.

## Tecnologías y arquitectura

- Java
- Programación Orientada a Objetos (POO).
- Arquitectura basada en el patrón MVC.

## Consideraciones

Esta versión corresponde a una implementación académica simplificada. Utiliza almacenamiento en memoria y simulaciones para ciertos procesos, como los pagos y las notificaciones. Por lo tanto, algunos requisitos de producción se encuentran contemplados en el diseño, pero no están implementados completamente.

# Adapter (Structural)

**One line:** Put a wrapper around a class with an incompatible interface so it fits the interface your code expects.

**Problem it solves:** A third-party SDK, legacy system or vendor API doesn't match your domain
interface (different method names, units, data formats). Without an adapter, vendor-specific
code leaks all over your services.

**Real backend use case:** Wrapping a payment provider SDK that works in cents/paise behind your
`PaymentGateway` interface, adapting a legacy SOAP or XML service to a clean Java interface, or
wrapping a courier API in microservices. Hexagonal architecture ("ports and adapters") is built on
this idea.

**Where Spring uses it:** Spring MVC's **`HandlerAdapter`** lets the `DispatcherServlet` call
different kinds of handlers (`@Controller` methods, `HttpRequestHandler`, and so on) through one
interface. Other examples are `JpaVendorAdapter` (Hibernate/EclipseLink) and
`MessageListenerAdapter` in Spring JMS/AMQP.

- `example/AdapterExample.java`: a legacy payment SDK adapted to your `PaymentGateway`
- `exercise/ShippingProviderExercise.java`: your turn

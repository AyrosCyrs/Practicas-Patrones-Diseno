# Práctica 03: Patrones Decorator y Adapter

## Problema

Un restaurante de baguettes (WaySub) tiene un menú personalizable: el cliente elige el tipo de pan y los ingredientes, y el precio se calcula según lo seleccionado (los ingredientes se pueden pedir repetidos, y se cobran las veces que se pidan).

Luego, el restaurante compra una cadena de pizzas ("Las pizzas de don cangrejo") que ya tiene su propio sistema de ingredientes y precios. Sin modificar ese sistema existente, se debe integrar para que el ticket de compra se vea igual de descriptivo que el de las baguettes.

## Patrones usados

- **Decorator**: para armar la baguette agregando ingredientes uno por uno, sin necesidad de crear una clase distinta por cada combinación posible
- **Adapter**: para conectar el sistema ya existente de pizzas (que no se podía modificar) con el sistema de tickets del restaurante, sin tocar el código original de las pizzas

## Cómo ejecutarlo

```bash
javac Main.java
java Main
```

El programa te preguntará si quieres una baguette o una pizza:
- **Baguette**: puedes ir agregando ingredientes hasta que decidas terminar
- **Pizza**: eliges entre 5 pizzas ya definidas

Al final se imprime el ticket con la descripción completa y el precio total.

## Nota

Esta práctica se resolvió de forma individual. El diagrama UML no se incluyó en la entrega original.
# Guía 6 · Torres de Hanói

Juego de las Torres de Hanói con interfaz gráfica en Java Swing. Cada torre es una pila enlazada y genérica escrita para el ejercicio. Curso Estructura de Datos, tercer semestre de Ingeniería de Software, Universidad Manuela Beltrán (2025).

## Cómo se juega

- Al iniciar pide la cantidad de discos (de 3 a 5) y los apila en la torre A, cada uno con un color al azar.
- Un clic sobre una torre levanta su disco superior; un clic sobre otra torre lo mueve allí, y un clic sobre la misma lo vuelve a bajar.
- No se puede poner un disco sobre otro más pequeño: el juego avisa «Movimiento no válido».
- La ventana lleva la cuenta de los movimientos.
- Se gana cuando todos los discos quedan en la torre C.

## Estructura

| Paquete | Contenido |
|---|---|
| `PilaEnlazada` | `Pila<T>` (`push`, `pop`, `peek`, `isEmpty`, `size` y constructor de copia) y su `Nodo<T>`. |
| `BackEnd` | `Juego`: las tres pilas, la validación de cada movimiento, el contador y la condición de victoria. `Disco`: identificador, color y estado. |
| `FrontEnd` | `front`: ventana principal y eventos del ratón. `PilaFront` y `basePilas`: dibujo de los discos, los postes y la base con `Graphics2D`. |
| `common` | Utilidades para pedir datos, validarlos y mostrar mensajes. |

## Diagramas

![Diagrama de clases](diagramaClases.png)

![Diagrama de casos de uso](diagramaCasosDeUso.png)

## Cómo ejecutarlo

Requiere JDK 23 o posterior y Maven.

```bash
mvn compile exec:java -Dexec.mainClass=FrontEnd.front
```

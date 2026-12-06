
# Sistema de Transporte Urbano


Este proyecto consiste en una aplicación desarrollada en Java que permite representar y gestionar una red de transporte mediante dos estructuras de datos principales: un árbol general y un grafo ponderado no dirigido.

El árbol representa la organización jerárquica del sistema, agrupando las estaciones por zonas geográficas. El grafo representa las conexiones entre estaciones y las distancias existentes entre ellas.

La aplicación permite administrar estaciones, consultar conexiones, visualizar recorridos y calcular caminos más cortos entre diferentes puntos de la red.


## Tecnologias Utilizadas

- Java 21.
- Apache Maven.
- JUnit 5.
- Git y GitHub.
- Visual Studio Code.

## Estructuras de datos implementadas

### Árbol general

Se utiliza para representar la jerarquía del sistema:

- Sistema de Transporte Urbano.
- Zonas: Norte, Centro y Sur.
- Estaciones pertenecientes a cada zona.

El árbol implementa operaciones de inserción, búsqueda, modificación, eliminación, consulta de padres e hijos, cálculo de niveles y altura, recorridos DFS y BFS, y representación visual.

### Grafo ponderado no dirigido

Se utiliza para representar las conexiones entre estaciones.

Características:
- 12 estaciones iniciales (vértices).
- 18 conexiones iniciales (aristas).
- Distancias expresadas en kilómetros.
- Implementación mediante listas de adyacencia.

Incluye operaciones para agregar y eliminar vértices y conexiones, consultar vecinos, calcular grados, verificar conexiones y obtener distancias.

### Algoritmos implementados

- **BFS (Breadth-First Search):** recorrido en anchura utilizando una cola.
- **DFS (Depth-First Search):** recorrido en profundidad mediante recursividad.
- **Dijkstra:** cálculo del camino de menor distancia entre dos estaciones.

## Funcionalidades principales

- Consultar todas las estaciones.
- Consultar estaciones por zona.
- Registrar nuevas estaciones.
- Registrar conexiones entre estaciones.
- Consultar estaciones vecinas.
- Consultar rutas disponibles.
- Consultar las estaciones que conforman una ruta.
- Consultar rutas que pasan por una estación.
- Calcular la distancia total de una ruta.
- Calcular el camino más corto entre estaciones.
- Visualizar la estructura jerárquica del árbol.
- Visualizar las conexiones del grafo.
- Ejecutar recorridos BFS y DFS.
## Ejecucion del proyecto

### Requisitos previos

- Tener instalado Java JDK 21.
- Tener instalado Apache Maven.
- Clonar el repositorio.

### Clonar el repositorio

```bash
git clone https://github.com/BPEINADOM/SistemaTransporteUrbano_ED
```

Ingresar a la carpeta del proyecto:

```bash
cd SistemaTransporteUrbano_ED
```

### Ejecutar las pruebas

Desde la carpeta que contiene el archivo `pom.xml`:

```bash
mvn clean test
```

### Ejecutar la aplicación

```bash
mvn exec:java -Dexec.mainClass="co.edu.udec.App"
```



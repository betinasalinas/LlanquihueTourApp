LlanquihueTourApp

Descripcion
Sistema de gestion de tours desarrollado en Java para la agencia Llanquihue Tour.
Lee los datos de los tours desde un archivo .txt, los almacena en un ArrayList
y permite recorrerlos y filtrarlos por tipo y precio.

Estructura de carpetas
LlanquihueTourApp/
 ├── src/
 │    ├── model/
 │    │    └── Tour.java          -> Clase que representa un tour
 │    ├── data/
 │    │    └── GestorDatos.java   -> Lee el archivo y carga el ArrayList
 │    └── ui/
 │         └── Main.java          -> Clase principal, muestra y filtra tours
 ├── tours.txt                    -> Archivo con los datos de los tours
 └── pom.xml

 Instrucciones para ejecutar

Abre el proyecto LlanquihueTourApp en NetBeans.
Haz clic derecho sobre Main.java -> Run File


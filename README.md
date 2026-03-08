# Práctica: Ciclo de Vida de una Activity en Android

## Alumno

Jose Antonio Mora Ramirez

## Objetivo / Expectativas

Conocer el ciclo de vida de una Activity en Android y comprender los
distintos estados por los que pasa una aplicación durante su ejecución.

## Competencias adquiridas

-   Comprender el ciclo de vida de una aplicación Android.
-   Identificar los distintos estados por los que pasa una Activity.
-   Utilizar los métodos del ciclo de vida para programar funcionalidad
    en diferentes momentos de la ejecución.

## Planteamiento

Se desarrolló una aplicación Android cuyo objetivo es mostrar un mensaje
**Toast** cada vez que la Activity pasa por uno de los métodos del ciclo
de vida. De esta manera es posible observar cuándo se ejecuta cada
método y comprender el comportamiento de la aplicación mientras
interactúa con el sistema operativo.

## Antecedentes

En Android, una aplicación está formada principalmente por **actividades
(Activities)**, que representan las pantallas con las que el usuario
interactúa.

El sistema operativo Android mantiene una **pila de actividades**.
Cuando el usuario navega entre pantallas, estas se agregan o eliminan de
la pila. Esto permite que el usuario pueda regresar a pantallas
anteriores utilizando el botón **Back**.

Cada Activity posee un **ciclo de vida**, es decir, una serie de estados
por los que pasa durante su existencia. Estos estados permiten al
sistema administrar recursos de manera eficiente.

## Estados del ciclo de vida

### Activa (Running)

La Activity está visible en pantalla y tiene el foco de atención del
usuario.

### Visible (Paused)

La Activity sigue visible pero ha perdido el foco de interacción porque
otra actividad aparece parcialmente sobre ella.

### Parada (Stopped)

La Activity ya no es visible para el usuario.

### Destruida (Destroyed)

La Activity es eliminada de la memoria por el sistema o cuando se invoca
el método `finish()`.

## Métodos del ciclo de vida

-   **onCreate()**
    -   Se ejecuta cuando la Activity se crea.
    -   Se utiliza para inicializar componentes, vistas o estructuras de
        datos.
-   **onStart()**
    -   Indica que la Activity está a punto de hacerse visible.
-   **onResume()**
    -   Se ejecuta cuando la Activity comienza a interactuar con el
        usuario.
-   **onPause()**
    -   Se ejecuta cuando la Activity pierde el foco porque otra
        Activity entra en primer plano.
-   **onStop()**
    -   Indica que la Activity ya no es visible.
-   **onRestart()**
    -   Se ejecuta cuando una Activity que estaba detenida vuelve a
        activarse.
-   **onDestroy()**
    -   Se ejecuta antes de que la Activity sea destruida.

## Desarrollo de la práctica

1.  Se creó una nueva aplicación llamada **CicloDeVida**.
2.  Se seleccionó una plantilla **Empty Activity**.
3.  Se renombró la actividad principal.
4.  Se agregó un `TextView` para mostrar información.
5.  Se implementaron los métodos del ciclo de vida dentro de
    `MainActivity`.
6.  En cada método se agregó un mensaje **Toast** indicando el estado
    actual.

## Funcionamiento de la aplicación

Cuando se ejecuta la aplicación, se pueden observar los siguientes
eventos:

1.  **onCreate()**
    -   Se ejecuta al iniciar la aplicación.
    -   Se inicializa la interfaz.
2.  **onStart()**
    -   La Activity se vuelve visible.
3.  **onResume()**
    -   La Activity comienza a interactuar con el usuario.

Si el usuario presiona el botón **Home**:

4.  **onPause()**
    -   La Activity pierde el foco.
5.  **onStop()**
    -   La Activity deja de ser visible.

Si el usuario vuelve a abrir la aplicación:

6.  **onRestart()**
    -   La Activity se reinicia.
7.  **onStart()**
    -   Vuelve a ser visible.
8.  **onResume()**
    -   Se reanuda la interacción.

Si la aplicación se cierra completamente:

9.  **onDestroy()**
    -   La Activity es destruida y liberada de memoria.

## Evidencias

Durante la ejecución se observaron los mensajes correspondientes a cada
método del ciclo de vida, confirmando el funcionamiento correcto de la
aplicación.

## Evidencias de ejecución

**Ejecución de onCreate() y onStart() al iniciar la aplicación**

![Ejecucion](images/ciclodevida1.png)

**cierro la aplicacio y de fondo de ejecuta onPause() y onStop()**


![Ejecucion](images/ciclodevida2.png)

**Al volver a abrir la aplicacion se muestra los mensajes de la ejecucion de onPause(), onStop() que se ejecutan al mandar la aplicacion al fondo onRestart() que se ejecuta al volver a abrir la aplicacion**

![Ejecucion](images/ciclodevida3.png)


## Conclusión

La práctica permitió comprender cómo Android gestiona el ciclo de vida
de una Activity y cómo cada método permite ejecutar acciones específicas
dependiendo del estado de la aplicación. Este conocimiento es
fundamental para desarrollar aplicaciones eficientes, manejar recursos
correctamente y mantener el estado de la interfaz de usuario.

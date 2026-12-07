==== Proyecto: Gestor de Tareas ====

Este reporitorio contiene la refactorización del poryecto Task Lista Kata, siguiendo los principios de diseño limpio (Clean Code, Primitive Obsession, Objetos de Valor) y aplicando la metodología de commits atómicos e incrementales mediante Git y Github.


// Refactorización implementada:

1. Objetos de valor (con la clase ID):
	- Se eliminó la obsesión por los tipos ptimitivos (long/int), encapsulando el identificador en una clase inmutable "Id".
	- Se desarrolló un soporte para identificadores alfanuméricos personalizados y validación estricta de formato (que no tuviera espacios ni carácteres especiales).
2. Soporte de fechas y plazos (utilizando DeadLine):
	- Se incorporó fechas límite (con LocalDate) en las tareas utilizando el método "Optional" para una gestión completa (especialmente de nulos).
	- Se implementó también el método comando "today" para filtrar y consultar rápidamente las fechas pendientes actuales.
3. Nuevos comandos de consola:
	- delete <ID>: Elimina tareas eficientemente por su identificador.
	- deadline <ID> <YYYY-MM-DD>: Asigna o actualiza la fecha límite de una tarea.
	- today: Muestra las tareas que cadurarán en el día actual.
4. Metodología de commits atómicos:
	- El historial del repositorio refleja paso por paso (con mensajes/commits) la implementación y evolución arquitectónica y funcional del código, facilitando su revisión y su mantenimiento. 


// Compilación y ejecución del proyecto

# Para poder ejecutar el proyecto, debemos situarnos en la carpeta raíz del proyecto y se podrá compilar mediante las herramientas preferentes o directamente en la clase principal:

javac com/codurance/training/task/TaskList.java
java com.codurance.training.tasks.TaskList

# Para compilar también se puede utilizar Ctrl + F9


// Comandos a utilizar

Al ejecutar el programa, se podrán utilizar los siguientes comandos:
	- show: Muestra todos los proyectos y tareas.
	- add project <nombre_proyecto>: Crea un nuevo proyecto.
	- add task <nombre_tarea> <descripción>: Añade una nueva tarea, con descripción y con un ID secuencial.
	- add task <nombre_tarea> #<id_personalizado>: Añade una tarea a un ID alfanumérico personalizado.
	- check <ID>: Marca una tarea como completada.
	- uncheck <ID>: Marca una tarea como pendiente.
	- deadline <ID> <YYYY-MM-DD>: Asigna una fecha límite a una tarea.
	- today: Muestra las tareas pendientes que tienen una fecha límite del día actual.
	- delete <ID>: Elimina una tarea mediante su identificador.
	- help: Muestra un listado con todos los comandos. 
	- quit: Cierra la aplicación (proyecto).


// Enlace para visualizar el repositorio

https://github.com/YaraaaBayas/Ampliaci-n-de-Entornos-de-Desarrollo

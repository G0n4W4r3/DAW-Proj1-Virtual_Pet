Pedro González Navarro
----------------------

Le pregunté a Héctor si podía realizar una serie de extensiones a esta actividad y me comentó que si.
Así que voy a citar por aquí todos los extras que he implementado y porqué:
- He usado varias librerías de más para poder hacer tanto una interfaz gráfica como otras utilidades para que el código estuviera mejor estructurado:
+ javax.swing, me la recomendó Héctor y me ha gustado bastante, aunque tuve problemas para integrar una herramienta para poder montar las interfaces en el IDE, así que las he metido a mano en el código y creado unas funciones para generar los diferentes elementos que he necesitado (como "addActionButton", para un elemento concreto, o "createGameOverPanel" para una UI en concreto).
+ java.awt, principalmente para asignar valores de tipo Color y definir ciertos grupos de layouts para las interfaces.
+ java.time, para poder poner cuando se muere una pet cuanto ha durado viva en una pantalla de Game Over, y para que las estadísticas vayan bajando ligeramente según se deja el juego encendido.
+ por último, java.util, para estructuras de datos que me venían bien en ciertas situaciones y para hacer randoms a la hora de inicializar los datos de las mascotas.
- He importado 4 assets de flaticon.com para darle un poco de gracia al asunto.
- En cuanto a la lógica del juego, he añadido que cuando una mascota muere doy la opción de crear otra y cuando se escoge la opción pelear doy la posibilidad de que la mascota pueda ganar la pelea y eso da un boost a sus estadísticas (también para darle un poco más de gracia).
- He intentado aplicar los patrones SOLID y GRASP un poco para, hipotéticamente, poder añadir más funcionalidades y sobretodo, añadir más opciones de adopción (a parte de perro o gato).

A grandes rasgos, eso sería todo!
import psycopg2
conexion = psycopg2.connect(
    database = "dvdrental",
    user = "odoo",
    password = "odoo",
    port = "5433"
)
cursor = conexion.cursor()

sentencia = "SELECT actor_id,first_name,last_name FROM actor WHERE actor_id BETWEEN 10 AND 40 ORDER BY actor_id"
cursor.execute(sentencia)
filas = cursor.fetchmany(6)
ids = []
nombre = []
apellidos = []
for fila in filas:
    ids.append(fila[0])
    nombre.append(fila[1].upper())
    apellidos.append(fila[2].upper())
nombre = sorted(nombre, reverse=True)
apellidos = sorted(apellidos, reverse=True)
nombre = tuple(nombre)
apellidos = tuple(apellidos)
for id,nombre,apellido in zip(ids,nombre,apellidos):
    print(f'{id:05d}')
    print(f'{nombre:<12s}')
    print(f'{apellido:-^14s}')
    with open("actores.txt", "a") as f:
        f.write(str(id) + ";" + nombre + ";" + apellido + "\n")

with open("actores.txt", "a") as f:
    f.write("Total;" + str(len(filas)))

cursor.close()
conexion.close()

import psycopg2

conexion = psycopg2.connect(
    database="dvdrental",
    user="odoo",
    password="odoo",
    port=5433
)
cursor = conexion.cursor()

actores = "SELECT actor_id, first_name FROM actor WHERE last_name LIKE '%a%'"
cursor.execute(actores)

diccionario = dict()
for i in range(0, 4):
    registro = cursor.fetchone()
    print(f"{float(registro[0]):04.1f}")
    print(f"{(registro[1]):>15s}")
    diccionario[registro[0]] = registro[1]
print(diccionario)
cursor.close()
conexion.close()
f = open("datos.txt", "a")
for id,nombre in diccionario.items():
    f.write(f"{id} -> {nombre} ")
    f.write("\n")



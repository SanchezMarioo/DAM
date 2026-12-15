import psycopg2
conexion = psycopg2.connect(
    user = "odoo",
    password = "odoo",
    port = 5433,
    database = "dvdrental"
)
cursor1 = conexion.cursor()

sentencia = "SELECT film_id, title FROM film WHERE length BETWEEN 100 AND 120"

cursor1.execute(sentencia)
identificadores = []
titulos = []
for fila in cursor1.fetchmany(3):
    identificadores.append(fila[0])
    titulos.append(fila[1])
    print(f"{float(fila[0]):06.2f}")
    print(f"{str(fila[1]):>20s}")
    with open("pelis.txt", "a") as f:
        f.write(str(fila[0]) + ";" + fila[1] + "\n")

cursor1.close()

import psycopg2

conexion = psycopg2.connect(
    database="dvdrental",
    user="odoo",
    password="odoo",
    port="5433"
)
cursor1 = conexion.cursor()
sentencia = "SELECT film_id,title FROM film WHERE length > 100 AND length < 120"
lista_ids = []
lista_titulos = []
cursor1.execute(sentencia)
lista = cursor1.fetchmany(5)
for sql in lista:
    with open("filmes.txt", "a") as f:
        f.write(str(sql[0]) + ":" + sql[1])
        f.write("\n")
    lista_ids.append(sql[0])
    lista_titulos.append(sql[1])
lista_ids.sort(reverse=True)
lista_titulos.sort(reverse=True)
ids = tuple(lista_ids)
titulos = tuple(lista_titulos)

for id, titulo in zip(ids, titulos):
    print(f"{float(id):06.2f}")
    print(f"{titulo:>20s}")


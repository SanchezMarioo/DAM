import psycopg2

f = open("filmes.txt", "r")
lista = list()
for linea in f.readlines():
    lineaTrans = lista.append(tuple(linea.strip().split(">")))
conexion = psycopg2.connect(
    database="dvdrental",
    user="odoo",
    password="odoo",
    port="5433"
)
cursor = conexion.cursor()
sentencia = "INSERT INTO film(film_id,title,length,language_id) VALUES (%s, %s, %s,1)"

for linea in lista:
    print(f"{float(linea[0]):05.1f}")
    print(f"{linea[1]:^12s}")
    cursor.execute(sentencia, linea)
conexion.commit()
cursor.close()
conexion.close()






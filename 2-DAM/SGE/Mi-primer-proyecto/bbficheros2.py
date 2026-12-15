import psycopg2
conexion = psycopg2.connect(
    user = "odoo",
    password = "odoo",
    port = "5433",
    database = "dvdrental"
)
lista_cat = []
with open("categorias.txt") as f:
    for linea in f:
        lineaTrans = linea.strip().split(";")
        print(f"{int(lineaTrans[0]):06.1f}")
        print(f"{lineaTrans[1]:^16s}")
        lista_cat.append((int(lineaTrans[0]), lineaTrans[1]))

print(lista_cat)
cursor = conexion.cursor()
sentencia = "INSERT INTO category(category_id,name) VALUES (%s,%s)"
for tupla in lista_cat:
    print(tupla)
    cursor.execute(sentencia, tupla)
conexion.commit()
conexion.close()

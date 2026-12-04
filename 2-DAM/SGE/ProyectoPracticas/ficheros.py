import psycopg2
datos = psycopg2.connect(
    database = "dvdrental",
    user = "odoo",
    password = "odoo",
    port = 5433,


)
lineas: list = []
f = open("datos.txt")
lineas = f.readlines()
f.close()
listaTrans: list = []
for linea in lineas:
    linea_trans = tuple(linea.strip().split(":"))
    print(f"{float(linea_trans[0]):06.2f}")
    print(f"{(linea_trans[1]):^10s}")
    listaTrans.append(linea_trans)

cursor1 = datos.cursor()
sentencia = f"INSERT INTO actor (actor_id,first_name,last_name) values( %s, %s, %s)"

for linea in listaTrans:
    cursor1.execute(sentencia,linea)
    print(linea)
datos.commit()
cursor1.close()
datos.close()




import psycopg2
conexion = psycopg2.connect(
    user = "odoo",
    password = "odoo",
    port = "5433",
    database = "dvdrental"
)
cursor1 = conexion.cursor()
sentencia = """
    SELECT customer_id,SUM(amount) 
    FROM payment 
    WHERE customer_id BETWEEN 1 AND 3 
    GROUP BY customer_id
    ORDER BY customer_id
    """
cursor1.execute(sentencia)
diccionario = {}
for registro in cursor1.fetchmany(12):
    print(registro)
    diccionario[registro[0]] = float(registro[1])
print(diccionario)
for item in diccionario.items():
    suma = sum(item)
    minimo = min(item)
    maximo = max(item)
print(suma, maximo,minimo)